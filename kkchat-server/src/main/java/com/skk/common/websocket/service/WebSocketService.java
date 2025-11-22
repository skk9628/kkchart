package com.skk.common.websocket.service;

import com.skk.common.websocket.doman.vo.resp.WSBaseResp;
import io.netty.channel.Channel;

public interface WebSocketService {
    /**
     * 处理所有ws连接的事件
     *
     * @param channel
     */
    void connect(Channel channel);

    /**
     * 处理用户登录请求，需要返回一张带code的二维码
     *
     * @param channel
     */
    void handleloginReq(Channel channel);

    void offLine(Channel channel);

    void scanLoginSuccess(Integer code, Long id);

    void waitAuthorize(Integer code);

    /**
     * 主动认证登录
     *
     * @param channel
     */
    void authorize(Channel channel, String data);


    /**
     * 推动消息给所有在线的人
     *
     * @param wsBaseResp 发送的消息体
     * @param skipUid    需要跳过的人
     */
    void sendToAllOnline(WSBaseResp<?> wsBaseResp, Long skipUid);




    /**
     * 推动消息给所有在线的人
     *
     * @param wsBaseResp 发送的消息体
     */
    void sendToAllOnline(WSBaseResp<?> wsBaseResp);



    void sendToUid(WSBaseResp<?> wsBaseResp, Long uid);
}
