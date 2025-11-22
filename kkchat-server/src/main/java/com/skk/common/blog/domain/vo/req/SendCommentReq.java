package com.skk.common.blog.domain.vo.req;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SendCommentReq {
    @NotNull
    @ApiModelProperty("动态id")
    private Long bid;

    @NotNull
    @ApiModelProperty("评论内容")
    private String content;

    @ApiModelProperty("父评论的id")
    private Long pid;

}