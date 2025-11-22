package com.skk.common.blog.dao;

import com.skk.common.blog.domain.entity.BlogTimeline;
import com.skk.common.blog.domain.vo.resp.BlogListResp;
import com.skk.common.blog.mapper.BlogTimelineMapper;
import com.skk.common.blog.service.IBlogTimelineService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.skk.common.common.domain.vo.req.CursorPageBaseReq;
import com.skk.common.common.domain.vo.resp.CursorPageBaseResp;
import com.skk.common.common.utils.CursorUtils;
import com.skk.common.user.domain.entity.UserFriend;
import lombok.val;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 用户动态时间线表 服务实现类
 * </p>
 *
 * @author <a>skk</a>
 * @since 2025-01-06
 */
@Service
public class BlogTimelineDao extends ServiceImpl<BlogTimelineMapper, BlogTimeline> implements IBlogTimelineService {

    public List<BlogTimeline> getMomentIds(Long uid) {
        return lambdaQuery()
                .eq(BlogTimeline::getUserId, uid)
                .select(BlogTimeline::getMomentId).list();
    }

    public CursorPageBaseResp<BlogTimeline> getBlogPage(Long uid, CursorPageBaseReq request) {
        return CursorUtils.getCursorPageByMysql(this, request,
                wrapper -> wrapper.eq(BlogTimeline::getUserId, uid), BlogTimeline::getId);
    }
}
