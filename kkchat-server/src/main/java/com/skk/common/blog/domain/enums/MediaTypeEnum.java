package com.skk.common.blog.domain.enums;


import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum MediaTypeEnum {
    IMG(1,"图片"),
    VIDEO(2,"视频");

    private final Integer type;
    private final String desc;
}
