package com.skk.common.blog.dao;

import com.skk.common.blog.domain.entity.BlogMomentMedia;
import com.skk.common.blog.mapper.BlogMomentMediaMapper;
import com.skk.common.blog.service.IBlogMomentMediaService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 动态媒体表 服务实现类
 * </p>
 *
 * @author <a>skk</a>
 * @since 2025-01-06
 */
@Service
public class BlogMomentMediaDao extends ServiceImpl<BlogMomentMediaMapper, BlogMomentMedia>{

    public List<BlogMomentMedia> getBlogUrls(Long id) {
        return lambdaQuery()
                .eq(BlogMomentMedia::getMomentId,id)
                .select(BlogMomentMedia::getMediaUrl)
                .list();
    }
}
