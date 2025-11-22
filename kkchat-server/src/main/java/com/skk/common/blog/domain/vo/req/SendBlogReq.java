package com.skk.common.blog.domain.vo.req;


import com.skk.common.blog.domain.entity.BlogMomentMedia;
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
public class SendBlogReq {
    @NotNull
    @ApiModelProperty("动态内容")
    private String content;

    @NotNull
    @ApiModelProperty("可见性")
    private Integer visibility;//枚举值


    @ApiModelProperty("图片或者视频的集合")
    private List<String> blogMomentMedias;
}
