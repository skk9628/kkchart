package com.skk.common.blog.domain.vo.req;


import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import javax.validation.constraints.NotNull;

@AllArgsConstructor
@Getter
@Builder
@Data
@NoArgsConstructor
public class DeleteBlogReq {
    @NotNull
    @ApiModelProperty("要删除的动态的ID")
    private Long momentId;
}
