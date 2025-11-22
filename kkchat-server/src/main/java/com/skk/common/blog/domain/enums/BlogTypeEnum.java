package com.skk.common.blog.domain.enums;


import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Description: 动态类型
 */
@AllArgsConstructor
@Getter
public enum BlogTypeEnum {
    TEXT(1,"纯文本动态"),
    IMG(2,"纯图片"),
    TEXT_IMG(3,"文字加图片"),
    VIDEO(4,"纯视频"),
    TEXT_VIDEO(5,"文字加视频");

    private final Integer type;
    private final String desc;

}
