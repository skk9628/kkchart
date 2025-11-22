package com.skk.common.blog.domain.vo.req;


import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import javax.validation.constraints.NotNull;

@AllArgsConstructor
@Getter
@Builder
@Data
@NoArgsConstructor
public class LikeReq {
    @NotNull
    @ApiModelProperty("动态的ID")
    private Long momentId;
}
