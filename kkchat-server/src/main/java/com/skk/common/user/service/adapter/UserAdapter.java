package com.skk.common.user.service.adapter;

import com.skk.common.user.domain.entity.User;
import me.chanjar.weixin.common.bean.WxOAuth2UserInfo;

import javax.jws.soap.SOAPBinding;

public class UserAdapter {
    public static User builderUserSave(String openId) {
        return User.builder().openId(openId).build();
    }

    public static User buildAuthorizeUser(Long id, WxOAuth2UserInfo userInfo) {
        return User.builder().id(id).name(userInfo.getNickname()).avatar(userInfo.getHeadImgUrl()).build();
    }
}
