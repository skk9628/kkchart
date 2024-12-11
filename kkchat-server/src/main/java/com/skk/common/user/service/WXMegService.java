package com.skk.common.user.service;

import me.chanjar.weixin.common.bean.WxOAuth2UserInfo;
import me.chanjar.weixin.mp.bean.message.WxMpXmlMessage;
import me.chanjar.weixin.mp.bean.message.WxMpXmlOutMessage;

public interface WXMegService {
    //用户扫码成功
    WxMpXmlOutMessage scan(WxMpXmlMessage WxMpXmlMessage);

    void authorize(WxOAuth2UserInfo userInfo);
}