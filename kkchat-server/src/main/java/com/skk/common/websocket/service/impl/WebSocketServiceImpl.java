package com.skk.common.websocket.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.json.JSONUtil;
import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.github.benmanes.caffeine.cache.CaffeineSpec;
import com.skk.common.common.event.UserOnlineEvent;
import com.skk.common.user.dao.UserDao;
import com.skk.common.user.domain.entity.IpInfo;
import com.skk.common.user.domain.entity.User;
import com.skk.common.user.domain.enums.RoleEnum;
import com.skk.common.user.service.IRoleService;
import com.skk.common.user.service.IUserRoleService;
import com.skk.common.user.service.LoginService;
import com.skk.common.websocket.NettyUtil;
import com.skk.common.websocket.doman.dto.WSChannelExtraDTO;
import com.skk.common.websocket.doman.enums.WSReqTypeEnum;
import com.skk.common.websocket.doman.vo.resp.WSBaseResp;
import com.skk.common.websocket.doman.vo.resp.WSLoginUrl;
import com.skk.common.websocket.service.WebSocketService;
import com.skk.common.websocket.service.adapter.WebSocketAdapter;
import io.netty.channel.Channel;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import me.chanjar.weixin.common.error.WxErrorException;
import me.chanjar.weixin.mp.api.WxMpService;
import me.chanjar.weixin.mp.bean.result.WxMpQrCodeTicket;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Date;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;


/*
*管理websocket的逻辑
* */
@Service
@Slf4j
public class WebSocketServiceImpl implements WebSocketService {
    @Autowired
    @Lazy
    private WxMpService wxMpService;
    @Autowired
    private UserDao userDao;
    @Autowired
    LoginService loginService;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    @Autowired
    private IRoleService iRoleService;
    @Autowired
    private ThreadPoolTaskExecutor threadPoolTaskExecutor;
    //管理用户的连接状态
    /**
     * 所有已连接的websocket连接列表和一些额外参数
     */
    private static final ConcurrentHashMap<Channel, WSChannelExtraDTO> ON_LINK_WS_MAP =new ConcurrentHashMap<>();
    public static final int MAXIMUM_SIZE = 1000;
    //临时保存code和channel的映射关系

    /**
     * 所有在线的用户和对应的socket
     */
    private static final ConcurrentHashMap<Long, CopyOnWriteArrayList<Channel>> ONLINE_UID_MAP = new ConcurrentHashMap<>();
    private static final Cache<Integer, Channel> WATT_LOGIN_MAP = Caffeine.newBuilder()
            .maximumSize(MAXIMUM_SIZE)  // 最大容量
            .expireAfterWrite(Duration.ofHours(1))  // 写入后1小时过期
            .build();  // 创建缓存
    public void connect(Channel channel) {
        ON_LINK_WS_MAP.put(channel,new WSChannelExtraDTO());
    }

    @Override
    public void handleloginReq(Channel channel) {
        //成随机不重复的登录码
        Integer code = generateLoginCode(channel);
        //请求微信接口，获取登录码地址
        WxMpQrCodeTicket wxMpQrCodeTicket = null;
        try {
            wxMpQrCodeTicket = wxMpService.getQrcodeService().qrCodeCreateTmpTicket(code,(int) Duration.ofHours(1).getSeconds());
        } catch (WxErrorException e) {
            throw new RuntimeException(e);
        }
        //返回给前端
        sendMsg(channel, WebSocketAdapter.buildResp(wxMpQrCodeTicket));
    }

    @Override
    public void offLine(Channel channel) {
        ON_LINK_WS_MAP.remove(channel);
        //用户下线
    }

    @Override
    public void scanLoginSuccess(Integer code, Long uid) {
        //确认连接在机器上
        Channel channel = WATT_LOGIN_MAP.getIfPresent(code);
        if(Objects.isNull(channel)){
            return;
        }
        User user=userDao.getById(uid);

        //移除code
        WATT_LOGIN_MAP.invalidate(code);
        //调用用户登陆模块，获取token
        String token=loginService.login(uid);
        //用户登陆,发送信息给前段
        loginSuccess(channel,user,token);//登陆成功发送消息给用户

    }

    //发送待授权消息
    @Override
    public void waitAuthorize(Integer code) {
        Channel channel = WATT_LOGIN_MAP.getIfPresent(code);
        if(Objects.isNull(channel)){
            return;
        }
        sendMsg(channel,WebSocketAdapter.buildwaitAuthorize());
    }

    @Override
    public void authorize(Channel channel, String token) {
        System.out.println("token:"+token);
        Long validUid = loginService.getValidUid(token);
        System.out.println("Uid;"+validUid);
        if(Objects.nonNull(validUid)){
           User user=userDao.getById(validUid);
           loginSuccess(channel,user,token);

        }else{
           sendMsg(channel,WebSocketAdapter.builderInvalidTokenResp());
        }
    }


    //给所有的在线用户发送消息
    @Override
    public void sendToAllOnline(WSBaseResp<?> wsBaseResp, Long skipUid) {
        ON_LINK_WS_MAP.forEach((channel, ext) -> {
            if (Objects.nonNull(skipUid) && Objects.equals(ext.getUid(), skipUid)) {
                return;
            }
            threadPoolTaskExecutor.execute(() -> sendMsg(channel, wsBaseResp));
        });

    }

    @Override
    public void sendToAllOnline(WSBaseResp<?> wsBaseResp) {
        sendToAllOnline(wsBaseResp,null);
    }

    @Override
    public void sendToUid(WSBaseResp<?> wsBaseResp, Long uid) {
        CopyOnWriteArrayList<Channel> channels = ONLINE_UID_MAP.get(uid);
        if (CollectionUtil.isEmpty(channels)) {
            log.info("用户：{}不在线", uid);
            return;
        }
        channels.forEach(channel -> {
            threadPoolTaskExecutor.execute(() -> sendMsg(channel, wsBaseResp));
        });
    }

    private void loginSuccess(Channel channel, User user, String token) {
        //保存channel的uid
        WSChannelExtraDTO wsChannelExtraDTO=ON_LINK_WS_MAP.get(channel);
        wsChannelExtraDTO.setUid(user.getId());
        //推送成功消息
        sendMsg(channel,WebSocketAdapter.buildResp(user,token,iRoleService.hasPower(user.getId(), RoleEnum.CHAT_MANAGER)));//登陆成功，发送消息给用户
        user.setLastOptTime(new Date());
        //设置ip信息
        user.refreshIp(NettyUtil.getAttr(channel,NettyUtil.IP));
        //todo 用户上线成功的事件,发布用户上线的事件
         applicationEventPublisher.publishEvent(new UserOnlineEvent(this,user));
    }

    private void sendMsg(Channel channel, WSBaseResp<?> resp) {
        channel.writeAndFlush(new TextWebSocketFrame(JSONUtil.toJsonStr(resp)));
    }

    /**
     * 用户上线
     */
    private void online(Channel channel, Long uid) {
        getOrInitChannelExt(channel).setUid(uid);
        ONLINE_UID_MAP.putIfAbsent(uid, new CopyOnWriteArrayList<>());
        ONLINE_UID_MAP.get(uid).add(channel);
        NettyUtil.setAttr(channel, NettyUtil.UID, uid);
    }



    /**
     * 如果在线列表不存在，就先把该channel放进在线列表
     *
     * @param channel
     * @return
     */
    private WSChannelExtraDTO getOrInitChannelExt(Channel channel) {
        WSChannelExtraDTO wsChannelExtraDTO =
                ON_LINK_WS_MAP.getOrDefault(channel, new WSChannelExtraDTO());
        WSChannelExtraDTO old = ON_LINK_WS_MAP.putIfAbsent(channel, wsChannelExtraDTO);
        return ObjectUtil.isNull(old) ? wsChannelExtraDTO : old;
    }

    /**
     * 用户下线
     * return 是否全下线成功
     */
    private boolean offline(Channel channel, Optional<Long> uidOptional) {
        ON_LINK_WS_MAP.remove(channel);
        if (uidOptional.isPresent()) {
            CopyOnWriteArrayList<Channel> channels = ONLINE_UID_MAP.get(uidOptional.get());
            if (CollectionUtil.isNotEmpty(channels)) {
                channels.removeIf(ch -> Objects.equals(ch, channel));
            }
            return CollectionUtil.isEmpty(ONLINE_UID_MAP.get(uidOptional.get()));
        }
        return true;
    }


    private Integer generateLoginCode(Channel channel) {
        Integer code;
        do{
            code= RandomUtil.randomInt(Integer.MAX_VALUE);
        }while(Objects.nonNull(WATT_LOGIN_MAP.asMap().put(code,channel)));
        return code;
    }
}
