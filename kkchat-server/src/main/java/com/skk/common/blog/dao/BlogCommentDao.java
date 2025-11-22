package com.skk.common.blog.dao;

import com.skk.common.blog.domain.entity.BlogComment;
import com.skk.common.blog.mapper.BlogCommentMapper;
import com.skk.common.blog.service.IBlogCommentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 朋友圈评论表 服务实现类
 * </p>
 *
 * @author <a>skk</a>
 * @since 2025-01-06
 */
@Service
public class BlogCommentDao extends ServiceImpl<BlogCommentMapper, BlogComment>{

    public List<BlogComment> getBlogComments(Long id) {
        return lambdaQuery()
                .eq(BlogComment::getMomentId,id)
                .eq(BlogComment::getState,0)
                .select(BlogComment::getId,BlogComment::getContent,BlogComment::getUserId,BlogComment::getParentCommentId,BlogComment::getCreatedAt)
                .orderByAsc(BlogComment::getCreatedAt)
                .list();
    }
}
