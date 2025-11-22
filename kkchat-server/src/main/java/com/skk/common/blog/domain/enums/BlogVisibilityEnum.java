package com.skk.common.blog.domain.enums;


import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum BlogVisibilityEnum {
    PUBLIC(1,"公开可见"),
    PRIVATE(2,"仅自己可见"),
    THREE(3,"好友可见");

    private final Integer type;
    private final String desc;

    public static String getDescByType(Integer type) {
        for (BlogVisibilityEnum visibility : BlogVisibilityEnum.values()) {
            if (visibility.getType().equals(type)) {
                return visibility.getDesc();
            }
        }
        return null;
    }

}
