package com.skk.common.blog.service;

import com.skk.common.blog.domain.entity.BlogLike;
import com.baomidou.mybatisplus.extension.service.IService;
import com.skk.common.blog.domain.vo.req.LikeReq;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 点赞表 服务类
 * </p>
 *
 * @author <a>skk</a>
 * @since 2025-01-06
 */
@Service
public interface IBlogLikeService {

    void like(Long uid, LikeReq req);

    void cancelLike(Long uid, LikeReq req);
}
