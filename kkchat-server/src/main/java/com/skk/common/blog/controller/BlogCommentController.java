package com.skk.common.blog.controller;


import com.skk.common.blog.domain.vo.req.DeleteCommentReq;
import com.skk.common.blog.domain.vo.req.LikeReq;
import com.skk.common.blog.domain.vo.req.SendBlogReq;
import com.skk.common.blog.domain.vo.req.SendCommentReq;
import com.skk.common.blog.service.IBlogCommentService;
import com.skk.common.blog.service.IBlogLikeService;
import com.skk.common.common.domain.vo.resp.ApiResult;
import com.skk.common.common.utils.RequestHolder;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import org.springframework.stereotype.Controller;

import javax.validation.Valid;

/**
 * <p>
 * 朋友圈评论表 前端控制器
 * </p>
 *
 * @author <a>skk</a>
 * @since 2025-01-06
 */
@Controller
@RestController
@RequestMapping("/capi/blogComment")
@Api(tags = "朋友圈评论点赞相关接口")
public class BlogCommentController {

    @Autowired
    private IBlogCommentService iBlogCommentService;
    @Autowired
    private IBlogLikeService iBlogLikeService;



    @PutMapping("/send")
    @ApiOperation("发送评论")
    public ApiResult<Void> sendComment(@Valid @RequestBody SendCommentReq req){
        Long uid= RequestHolder.get().getUid();
        iBlogCommentService.sendcomment(uid,req);
        return ApiResult.success();
    }

    @DeleteMapping("/deleteComment")
    @ApiOperation("删除评论")
    public ApiResult<Void> deleteComment(@Valid @RequestBody DeleteCommentReq req){
        Long uid= RequestHolder.get().getUid();
        iBlogCommentService.deleteComment(uid,req);
        return ApiResult.success();
    }


    @PutMapping("/like")
    @ApiOperation("点赞")
    public ApiResult<Void> like(@Valid @RequestBody LikeReq req){
        Long uid= RequestHolder.get().getUid();
        iBlogLikeService.like(uid,req);
        return ApiResult.success();
    }

    @DeleteMapping("/cancelLike")
    @ApiOperation("取消点赞")
    public ApiResult<Void> cancelLike(@Valid @RequestBody  LikeReq req){
        Long uid= RequestHolder.get().getUid();
        iBlogLikeService.cancelLike(uid,req);
        return ApiResult.success();
    }


}

