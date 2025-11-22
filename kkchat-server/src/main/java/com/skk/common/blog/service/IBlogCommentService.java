package com.skk.common.blog.service;

import com.skk.common.blog.domain.entity.BlogComment;
import com.baomidou.mybatisplus.extension.service.IService;
import com.skk.common.blog.domain.vo.req.DeleteCommentReq;
import com.skk.common.blog.domain.vo.req.SendCommentReq;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 朋友圈评论表 服务类
 * </p>
 *
 * @author <a>skk</a>
 * @since 2025-01-06
 */
@Service
public interface IBlogCommentService{

    void sendcomment(Long uid, SendCommentReq req);

    void deleteComment(Long uid, DeleteCommentReq req);
}
