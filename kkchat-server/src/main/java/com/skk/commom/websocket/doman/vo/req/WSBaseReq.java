package com.skk.commom.websocket.doman.vo.req;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class WSBaseReq {
    /**
     * @see com.skk.commom.websocket.doman.enums.WSReqTypeEnum
     */
    private int type;
    private String data;
}
