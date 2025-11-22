package com.skk.common.blog.service.impl;

import com.skk.common.blog.dao.BlogCommentDao;
import com.skk.common.blog.domain.entity.BlogComment;
import com.skk.common.blog.domain.vo.req.DeleteCommentReq;
import com.skk.common.blog.domain.vo.req.SendCommentReq;
import com.skk.common.blog.service.IBlogCommentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class IBlogCommentServiceImpl implements IBlogCommentService {

    @Autowired
    private BlogCommentDao blogCommentDao;

    @Override
    public void sendcomment(Long uid, SendCommentReq req) {
        BlogComment blogComment=BlogComment
                .builder()
                .momentId(req.getBid())
                .userId(uid)
                .content(req.getContent())
                .parentCommentId(req.getPid()).build();
        blogCommentDao.save(blogComment);
    }

    @Override
    public void deleteComment(Long uid, DeleteCommentReq req) {
        BlogComment comment=BlogComment.builder().id(req.getCommentId()).state(1).build();
        blogCommentDao.updateById(comment);
    }
}
