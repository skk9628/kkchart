package com.skk.common.websocket.doman.vo.req;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class WSBaseReq {
    /**
     * @see com.skk.common.websocket.doman.enums.WSReqTypeEnum
     */
    private int type;
    private String data;
}
