package com.skk.common.blog.domain.vo.resp;

import com.skk.common.user.domain.entity.MyComment;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;
import java.util.List;



@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BlogListResp {

    @ApiModelProperty("动态的id")
    private Long id;

    @ApiModelProperty("发送人的uid")
    private Long uid;

    @ApiModelProperty("动态内容")
    private String content;

    @ApiModelProperty("点赞数")
    private Integer starNum;

    @ApiModelProperty("评论数")
    private Integer commentNum;

    @ApiModelProperty("可见性")
    private String visibility;

    @ApiModelProperty("发布动态的时间")
    private Date time;

    @ApiModelProperty("图片URL集合")
    private List<String> urlList;

    @ApiModelProperty("评论集合")
    private List<MyComment> comments;


}
