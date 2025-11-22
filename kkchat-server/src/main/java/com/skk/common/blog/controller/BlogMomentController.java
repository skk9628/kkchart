package com.skk.common.blog.controller;


import com.skk.common.blog.domain.vo.req.DeleteBlogReq;
import com.skk.common.blog.domain.vo.req.SendBlogReq;
import com.skk.common.blog.domain.vo.req.UpdateReviseReq;
import com.skk.common.blog.domain.vo.resp.BlogListResp;
import com.skk.common.blog.service.IBlogMomentService;
import com.skk.common.common.domain.vo.req.CursorPageBaseReq;
import com.skk.common.common.domain.vo.resp.ApiResult;
import com.skk.common.common.domain.vo.resp.CursorPageBaseResp;
import com.skk.common.common.utils.RequestHolder;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import org.springframework.stereotype.Controller;

import javax.validation.Valid;

/**
 * <p>
 * 动态表 前端控制器
 * </p>
 *
 * @author <a>skk</a>
 * @since 2025-01-06
 */
@Slf4j
@Controller
@RestController
@Api(tags = "朋友圈相关接口")
@RequestMapping("/capi/blog")
public class BlogMomentController {


    @Autowired
    private IBlogMomentService iBlogMomentService;

    @PutMapping("/send")
    @ApiOperation("发送动态")
    public ApiResult<Void> sendBlog(@Valid @RequestBody SendBlogReq sendBlogReq){
        Long uid=RequestHolder.get().getUid();
        iBlogMomentService.sendBlog(uid,sendBlogReq);
        return ApiResult.success();
    }


    @DeleteMapping("/deleteBlog")
    @ApiOperation("删除动态")
    public ApiResult<Void> deleteBlog(@Valid @RequestBody DeleteBlogReq deleteBlogReq){
        Long uid=RequestHolder.get().getUid();
        iBlogMomentService.deleteBlog(uid,deleteBlogReq);
        return ApiResult.success();
    }

    @PutMapping("/changeVisibility")
    @ApiOperation("更改动态可见范围")
    public ApiResult<Void> revise(@Valid @RequestBody UpdateReviseReq updateReviseReq){
        Long uid=RequestHolder.get().getUid();
        iBlogMomentService.updateRevise(uid,updateReviseReq);
        return ApiResult.success();
    }

    @GetMapping("/getBlogList")
    @ApiOperation("获取朋友圈列表")
    public ApiResult<CursorPageBaseResp<BlogListResp>> getBlogList( CursorPageBaseReq request){
        Long uid=RequestHolder.get().getUid();
        CursorPageBaseResp<BlogListResp> blogListResp=iBlogMomentService.getBlogList(uid,request);
        return ApiResult.success(blogListResp);
    }

    @GetMapping("/getMyBlogList")
    @ApiOperation("获取朋我的朋友圈列表")
    public ApiResult<CursorPageBaseResp<BlogListResp>> getMyBlogList( CursorPageBaseReq request){
        Long uid=RequestHolder.get().getUid();
        CursorPageBaseResp<BlogListResp> blogListResp=iBlogMomentService.getMyBlogList(uid,request);
        return ApiResult.success(blogListResp);
    }

}

