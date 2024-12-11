package com.skk.common.websocket.service.impl;

import cn.hutool.core.util.RandomUtil;
import cn.hutool.json.JSONUtil;
import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.github.benmanes.caffeine.cache.CaffeineSpec;
import com.skk.common.user.dao.UserDao;
import com.skk.common.user.domain.entity.User;
import com.skk.common.user.service.LoginService;
import com.skk.common.websocket.doman.dto.WSChannelExtraDTO;
import com.skk.common.websocket.doman.enums.WSReqTypeEnum;
import com.skk.common.websocket.doman.vo.resp.WSBaseResp;
import com.skk.common.websocket.doman.vo.resp.WSLoginUrl;
import com.skk.common.websocket.service.WebSocketService;
import com.skk.common.websocket.service.adapter.WebSocketAdapter;
import io.netty.channel.Channel;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import lombok.val;
import me.chanjar.weixin.common.error.WxErrorException;
import me.chanjar.weixin.mp.api.WxMpService;
import me.chanjar.weixin.mp.bean.result.WxMpQrCodeTicket;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;


/*
*管理websocket的逻辑
* */
@Service
public class WebSocketServiceImpl implements WebSocketService {
    @Autowired
    @Lazy
    private WxMpService wxMpService;
    @Autowired
    private UserDao userDao;
    @Autowired
    LoginService loginService;
    //管理用户的连接状态
    private static final ConcurrentHashMap<Channel, WSChannelExtraDTO> ON_LINK_WS_MAP =new ConcurrentHashMap<>();
    public static final int MAXIMUM_SIZE = 1000;
    //临时保存code和channel的映射关系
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
        sendMsg(channel,WebSocketAdapter.buildResp(user,token));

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

    private void sendMsg(Channel channel, WSBaseResp<?> resp) {
        channel.writeAndFlush(new TextWebSocketFrame(JSONUtil.toJsonStr(resp)));
    }

    private Integer generateLoginCode(Channel channel) {
        Integer code;
        do{
            code= RandomUtil.randomInt(Integer.MAX_VALUE);
        }while(Objects.nonNull(WATT_LOGIN_MAP.asMap().put(code,channel)));
        return code;
    }
}
