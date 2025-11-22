package com.skk.common.user.domain.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.util.Date;


@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MyComment {

    @ApiModelProperty("评论的id")
    Long id;
    @ApiModelProperty("评论人的uid")
    Long uid1;
    @ApiModelProperty("回复的人的uid")
    Long uid2;
    @ApiModelProperty("评论内容")
    String content;
    @ApiModelProperty("评论的时间")
    private Date time;
}