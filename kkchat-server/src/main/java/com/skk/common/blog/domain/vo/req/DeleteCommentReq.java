package com.skk.common.blog.domain.vo.req;


import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import javax.validation.constraints.NotNull;

@AllArgsConstructor
@Getter
@Builder
@Data
@NoArgsConstructor
public class DeleteCommentReq {
    @NotNull
    @ApiModelProperty("要删除的评论的ID")
    private Long commentId;
}
