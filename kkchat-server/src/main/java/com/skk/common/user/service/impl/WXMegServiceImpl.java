package com.skk.common.user.service.impl;

import cn.hutool.core.util.StrUtil;
import com.skk.common.user.dao.UserDao;
import com.skk.common.user.domain.entity.User;
import com.skk.common.user.service.UserService;
import com.skk.common.user.service.WXMegService;
import com.skk.common.user.service.adapter.TextBuilder;
import com.skk.common.user.service.adapter.UserAdapter;
import com.skk.common.websocket.service.WebSocketService;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import me.chanjar.weixin.common.bean.WxOAuth2UserInfo;
import me.chanjar.weixin.mp.api.WxMpService;
import me.chanjar.weixin.mp.bean.message.WxMpXmlMessage;
import me.chanjar.weixin.mp.bean.message.WxMpXmlOutMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.net.URLEncoder;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Service
public class WXMegServiceImpl implements WXMegService {
    //openid和登陆code的关系。
    private static final ConcurrentHashMap<String,Integer> WATT_AUTHORIZE_MAP=new ConcurrentHashMap<>();
    @Autowired
    private WebSocketService webSocketService;

    @Value("${wx.mp.callback}")
    private String callback;
    public static final String URL="https://open.weixin.qq.com/connect/oauth2/authorize?appid=%s&redirect_uri=%s&response_type=code&scope=snsapi_userinfo&state=STATE#wechat_redirect";
    @Autowired
    private UserDao userDao;
    @Autowired
    private UserService userService;
    @Autowired
    @Lazy
    private WxMpService wxMpService;
    @Override
    public WxMpXmlOutMessage scan(WxMpXmlMessage wxMpXmlMessage) {
        String openId = wxMpXmlMessage.getFromUser();
        Integer code=getEventKey(wxMpXmlMessage);
        if(Objects.isNull(code)){
            return null;
        }
        User user=userDao.getByOpenId(openId);
        boolean register=Objects.nonNull(user);
        boolean authorized=register&&StrUtil.isNotBlank(user.getAvatar());
        //如果user不为空且头像不为空，则成功！
        if (register&&authorized){
            //登陆成功的逻辑，给前段的channel推送消息
            webSocketService.scanLoginSuccess(code,user.getId());
            System.out.println("登陆成功");
        }
        if(!register){
            User userInsert=UserAdapter.builderUserSave(openId);
            userService.register(userInsert);
        }

        System.out.println("推送链接");
        WATT_AUTHORIZE_MAP.put(openId,code);
        webSocketService.waitAuthorize(code);
        //推送链接,授权URL
        String skipUrl = String.format(URL, wxMpService.getWxMpConfigStorage().getAppId(), URLEncoder.encode(callback + "/wx/portal/public/callBack"));

        return TextBuilder.build("请点击链接授权：<a href=\"" + skipUrl + "\">登录</a>",wxMpXmlMessage,wxMpService);
    }

    @Override
    public void authorize(WxOAuth2UserInfo userInfo) {
        String openId=userInfo.getOpenid();
        User user=userDao.getByOpenId(openId);
        //更新用户信息
        if(StrUtil.isBlank(user.getAvatar())){
            fillUserInfo(user.getId(),userInfo);
        }
        //通过code找到用户channel进行登录
        Integer code = WATT_AUTHORIZE_MAP.remove(openId);
        webSocketService.scanLoginSuccess(code,user.getId());
    }

    private void fillUserInfo(Long id, WxOAuth2UserInfo userInfo) {
        User user=UserAdapter.buildAuthorizeUser(id,userInfo);
        userDao.updateById(user);
    }

    private static Integer getEventKey(WxMpXmlMessage wxMpXmlMessage) {
        try{
            String eventKey= wxMpXmlMessage.getEventKey();
            String code=eventKey.replace("qrscene_","");
            return Integer.parseInt(code);
        }catch (Exception e){
            log.error("getEventKey error"+e);
            return null;
        }

    }


}
