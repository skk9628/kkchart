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
 * 朋友圈评论表
 * </p>
 *
 * @author <a>skk</a>
 * @since 2025-01-06
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("blog_comment")
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class BlogComment implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 评论ID
     */
      @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 关联的动态ID（外键，关联 moment 表）
     */
    @TableField("moment_id")
    private Long momentId;

    /**
     * 评论者的用户ID（外键，关联 user 表）
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 评论内容
     */
    @TableField("content")
    private String content;

    /**
     * 父评论ID，如果是一级评论则为 NULL
     */
    @TableField("parent_comment_id")
    private Long parentCommentId;

    /**
     * 评论时间
     */
    @TableField("created_at")
    private Date createdAt;

    /**
     * 是否被删除
     */
    @TableField("state")
    private Integer state;


}
