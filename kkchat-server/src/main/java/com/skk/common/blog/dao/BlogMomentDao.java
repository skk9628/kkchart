package com.skk.common.blog.dao;

import com.skk.common.blog.domain.entity.BlogMoment;
import com.skk.common.blog.domain.entity.BlogTimeline;
import com.skk.common.blog.domain.vo.resp.BlogListResp;
import com.skk.common.blog.mapper.BlogMomentMapper;
import com.skk.common.blog.service.IBlogMomentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.skk.common.blog.service.IBlogTimelineService;
import com.skk.common.common.domain.vo.req.CursorPageBaseReq;
import com.skk.common.common.domain.vo.resp.CursorPageBaseResp;
import com.skk.common.common.utils.CursorUtils;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 动态表 服务实现类
 * </p>
 *
 * @author <a>skk</a>
 * @since 2025-01-06
 */
@Service
public class BlogMomentDao extends ServiceImpl<BlogMomentMapper, BlogMoment>{


    //获取我的动态列表
    public CursorPageBaseResp<BlogMoment> getMyBlogPage(Long uid, CursorPageBaseReq request) {
        return CursorUtils.getCursorPageByMysql(this, request,
                wrapper -> wrapper.eq(BlogMoment::getUserId, uid)
                        .eq(BlogMoment::getState,0), BlogMoment::getId);
    }

    public void deleteBlog(Long commentId) {
        BlogMoment moment=BlogMoment.builder().id(commentId).state(1).build();//逻辑删除
        updateById(moment);
    }


    public BlogMoment selectUId(Long momentId) {
        return lambdaQuery()
                .eq(BlogMoment::getId,momentId)
                .select(BlogMoment::getUserId)
                .one();
    }

    public void updateRevise(Long momentId, Integer visibility) {
        BlogMoment moment=BlogMoment.builder().id(momentId).visibility(visibility).build();//更新可见范围
        updateById(moment);
    }

}
