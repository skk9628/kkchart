package com.skk.common.websocket.service.adapter;

import com.skk.common.common.domain.enums.YesOrNoEnum;
import com.skk.common.user.domain.entity.User;
import com.skk.common.websocket.doman.enums.WSReqTypeEnum;
import com.skk.common.websocket.doman.enums.WSRespTypeEnum;
import com.skk.common.websocket.doman.vo.resp.WSBaseResp;
import com.skk.common.websocket.doman.vo.resp.WSLoginSuccess;
import com.skk.common.websocket.doman.vo.resp.WSLoginUrl;
import me.chanjar.weixin.mp.bean.result.WxMpQrCodeTicket;

public class WebSocketAdapter {
    public static WSBaseResp<?> buildResp(WxMpQrCodeTicket wxMpQrCodeTicket) {
        WSBaseResp<WSLoginUrl> resp=new WSBaseResp<>();
        resp.setType(WSReqTypeEnum.LOGIN.getType());
        resp.setData(new WSLoginUrl(wxMpQrCodeTicket.getUrl()));
        return resp;
    }

    public static WSBaseResp<?> buildResp(User user, String token) {
        WSBaseResp<WSLoginSuccess> resp=new WSBaseResp<>();
        resp.setType(WSRespTypeEnum.LOGIN_SUCCESS.getType());
        WSLoginSuccess build=WSLoginSuccess.builder()
                        .avatar(user.getAvatar()).name(user.getName()).token(token).uid(user.getId()).build();
        resp.setData(build);
        return resp;
    }

    public static WSBaseResp<?> buildwaitAuthorize() {
        WSBaseResp<String> resp=new WSBaseResp<>();
        resp.setType(WSRespTypeEnum.LOGIN_SCAN_SUCCESS.getType());
        return resp;
    }

    public static WSBaseResp<?> builderInvalidTokenResp() {
        WSBaseResp<String> resp=new WSBaseResp<>();
        resp.setType(WSRespTypeEnum.INVALIDATE_TOKEN.getType());
        resp.setData("token已经失效");
        return resp;
    }

    public static WSBaseResp<?> buildResp(User user, String token, boolean power) {
        WSBaseResp<WSLoginSuccess> resp=new WSBaseResp<>();
        resp.setType(WSRespTypeEnum.LOGIN_SUCCESS.getType());
        WSLoginSuccess build=WSLoginSuccess.builder()
                .avatar(user.getAvatar()).name(user.getName()).token(token).uid(user.getId()).power(power? YesOrNoEnum.YES.getStatus():YesOrNoEnum.NO.getStatus()).build();
        resp.setData(build);
        return resp;
    }
}
