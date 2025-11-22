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
 * 点赞表
 * </p>
 *
 * @author <a>skk</a>
 * @since 2025-01-06
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("blog_like")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BlogLike implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 点赞记录ID
     */
      @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 关联的动态ID（外键，关联 moment 表）
     */
    @TableField("moment_id")
    private Long momentId;

    /**
     * 点赞者的用户ID（外键，关联 user 表）
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 点赞时间
     */
    @TableField("created_at")
    private Date createdAt;

    /**
     * 是否被删
     */
    @TableField("state")
    private Integer state;


}
