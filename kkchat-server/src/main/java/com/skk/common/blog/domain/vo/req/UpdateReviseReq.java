package com.skk.common.blog.domain.vo.req;


import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotNull;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UpdateReviseReq {
    @NotNull
    @ApiModelProperty("要修改的动态的ID")
    private Long momentId;

    @NotNull
    @ApiModelProperty("要修改的动态的可见范围")
    private Integer visibility;

}
