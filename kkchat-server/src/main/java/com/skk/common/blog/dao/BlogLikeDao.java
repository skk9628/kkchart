package com.skk.common.blog.dao;

import com.baomidou.mybatisplus.extension.conditions.update.LambdaUpdateChainWrapper;
import com.skk.common.blog.domain.entity.BlogLike;
import com.skk.common.blog.domain.vo.req.LikeReq;
import com.skk.common.blog.mapper.BlogLikeMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 点赞表 服务实现类
 * </p>
 *
 * @author <a>skk</a>
 * @since 2025-01-06
 */
@Service
public class BlogLikeDao extends ServiceImpl<BlogLikeMapper, BlogLike>{

    public Integer getStarCount(Long id) {
        return lambdaQuery()
                .eq(BlogLike::getMomentId,id)
                .eq(BlogLike::getState,0)
                .count();
    }

    public void cancelLike(Long uid, LikeReq req) {
        lambdaUpdate()
                .eq(BlogLike::getMomentId,req.getMomentId())
                .eq(BlogLike::getUserId,uid)
                .set(BlogLike::getState,1)
                .update();


    }
}
