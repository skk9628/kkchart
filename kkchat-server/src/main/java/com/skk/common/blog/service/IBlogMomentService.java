package com.skk.common.blog.service;

import com.skk.common.blog.domain.vo.req.DeleteBlogReq;
import com.skk.common.blog.domain.vo.req.SendBlogReq;
import com.skk.common.blog.domain.vo.req.UpdateReviseReq;
import com.skk.common.blog.domain.vo.resp.BlogListResp;
import com.skk.common.common.domain.vo.req.CursorPageBaseReq;
import com.skk.common.common.domain.vo.resp.CursorPageBaseResp;

/**
 * <p>
 * 动态表 服务类
 * </p>
 *
 * @author <a>skk</a>
 * @since 2025-01-06
 */
public interface IBlogMomentService{
    /*
    * 发送动态
    * */
    void sendBlog(Long uid , SendBlogReq sendBlogReq);

    /*
    * 删除动态
    * */
    void deleteBlog(Long uid,DeleteBlogReq deleteBlogReq);

    /*
     * 修改可见范围
     * */
    void updateRevise(Long uid, UpdateReviseReq updateReviseReq);

    CursorPageBaseResp<BlogListResp> getBlogList(Long uid, CursorPageBaseReq request);

    /*
     * 获取个人动态列表
     * */
    CursorPageBaseResp<BlogListResp> getMyBlogList(Long uid,CursorPageBaseReq request);
}
