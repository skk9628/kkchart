package com.skk.common.blog.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import java.util.Date;

import lombok.*;

/**
 * <p>
 * 动态表
 * </p>
 *
 * @author <a>skk</a>
 * @since 2025-01-06
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
@TableName("blog_moment")
public class BlogMoment implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 动态唯一ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 发布动态的用户ID
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 动态内容（可以是文字）
     */
    @TableField("content")
    private String content;

    /**
     * 动态类型：0-文字，1-图片，2-视频等
     */
    @TableField("type")
    private Integer type;

    /**
     * 可见性：0-公开，1-仅好友，2-部分好友，3-仅自己等
     */
    @TableField("visibility")
    private Integer visibility;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private Date createTime;

    /**
     * 修改时间
     */
    @TableField("update_time")
    private Date updateTime;


    /**
     * 是否被删除
     */
    @TableField("state")
    private int state;

}
