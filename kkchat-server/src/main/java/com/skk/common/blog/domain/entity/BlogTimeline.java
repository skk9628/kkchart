package com.skk.common.blog.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * <p>
 * 用户动态时间线表
 * </p>
 *
 * @author <a>skk</a>
 * @since 2025-01-06
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("blog_timeline")
@AllArgsConstructor
@NoArgsConstructor
public class BlogTimeline implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 时间线记录ID
     */
      @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户ID（外键，关联 user 表）
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 关联的动态ID（外键，关联 moment 表）
     */
    @TableField("moment_id")
    private Long momentId;

    /**
     * 时间线加入时间
     */
    @TableField("created_at")
    private Date createdAt;


}
