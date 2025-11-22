package com.skk.common.blog.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 动态媒体表
 * </p>
 *
 * @author <a>skk</a>
 * @since 2025-01-06
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("blog_moment_media")
public class BlogMomentMedia implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 媒体唯一ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 关联的动态ID（外键，关联 moment 表）
     */
    @TableField("moment_id")
    private Long momentId;

    /**
     * 媒体文件URL
     */
    @TableField("media_url")
    private String mediaUrl;

    /**
     * 媒体类型：1-图片，2-视频等
     */
    @TableField("media_type")
    private Integer mediaType;

    /**
     * 排序字段，用于排列媒体文件
     */
    @TableField("sort_order")
    private Integer sortOrder;


}
