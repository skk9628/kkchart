package com.skk.common.user.domain.enums;

import lombok.*;

@Getter
@AllArgsConstructor
public enum FriendTypeEnum {
    NORMAL(0,"普通好友"),
    BEST(1,"特别关心");

    private final Integer type;
    private final String desc;
}
