package com.skk.common.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.skk.common.blog.dao.BlogLikeDao;
import com.skk.common.blog.domain.entity.BlogLike;
import com.skk.common.blog.domain.vo.req.LikeReq;
import com.skk.common.blog.service.IBlogLikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class IBlogLikeServiceImpl implements IBlogLikeService {

    @Autowired
    private BlogLikeDao blogLikeDao;

    @Override
    public void like(Long uid, LikeReq req) {
        int count=blogLikeDao.lambdaQuery()
                .eq(BlogLike::getUserId,uid)
                .eq(BlogLike::getMomentId,req.getMomentId())
                .count();
        if(count==0){
            BlogLike blogLike=BlogLike
                    .builder()
                    .userId(uid)
                    .momentId(req.getMomentId())
                    .build();
            blogLikeDao.save(blogLike);
        }else {
            blogLikeDao.lambdaUpdate()
                    .eq(BlogLike::getMomentId,req.getMomentId())
                    .eq(BlogLike::getUserId,uid)
                    .set(BlogLike::getState,0)
                    .update();
        }
    }

    @Override
    public void cancelLike(Long uid, LikeReq req) {
        blogLikeDao.cancelLike(uid,req);
    }
}
