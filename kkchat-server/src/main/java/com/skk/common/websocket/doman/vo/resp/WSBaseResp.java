package com.skk.common.websocket.doman.vo.resp;

import lombok.*;

/**
 * Description: ws的基本返回信息体
 * Author: <a href="https://github.com/zongzibinbin">abin</a>
 * Date: 2023-03-19
 */
@Data
@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class WSBaseResp<T> {
    /**
     * ws推送给前端的消息
     * @see com.skk.common.websocket.doman.enums.WSRespTypeEnum
     * @see
     */
    private Integer type;
    private T data;
}
