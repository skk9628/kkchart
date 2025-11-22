package com.skk.common.blog.service.impl;

import com.skk.common.blog.dao.*;
import com.skk.common.blog.domain.entity.BlogComment;
import com.skk.common.blog.domain.entity.BlogMoment;
import com.skk.common.blog.domain.entity.BlogMomentMedia;
import com.skk.common.blog.domain.entity.BlogTimeline;
import com.skk.common.blog.domain.enums.BlogVisibilityEnum;
import com.skk.common.blog.domain.vo.req.DeleteBlogReq;
import com.skk.common.blog.domain.vo.req.SendBlogReq;
import com.skk.common.blog.domain.vo.req.UpdateReviseReq;
import com.skk.common.blog.domain.vo.resp.BlogListResp;
import com.skk.common.blog.service.IBlogMomentService;
import com.skk.common.common.domain.vo.req.CursorPageBaseReq;
import com.skk.common.common.domain.vo.resp.CursorPageBaseResp;
import com.skk.common.common.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.skk.common.user.domain.entity.MyComment;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class IBlogMomentServiceImpl implements IBlogMomentService {


    @Autowired
    private BlogMomentDao blogMomentDao;

    @Autowired
    private BlogMomentMediaDao blogMomentMediaDao;

    @Autowired
    private BlogTimelineDao blogTimelineDao;

    @Autowired
    private BlogCommentDao blogCommentDao;

    @Autowired
    private BlogLikeDao blogLikeDao;


    @Override
    @Transactional
    public void sendBlog(Long uid,SendBlogReq sendBlogReq) {//发送动态
        BlogMoment moment=BlogMoment.builder()//组装动态
                .userId(uid)
                .content(sendBlogReq.getContent())
                .type(3)
                .visibility(sendBlogReq.getVisibility())
                .build();
        blogMomentDao.save(moment);//插入动态
//        if(sendBlogReq.getType().equals( BlogTypeEnum.TEXT.getType())){//判断是不是纯文本动态
//            return;
//        }
        Long momentId=moment.getId();
        List<String> mediaUrl=sendBlogReq.getBlogMomentMedias();
        List<BlogMomentMedia> blogMomentMediaList=new ArrayList<>();
        mediaUrl.forEach((media) -> {
            BlogMomentMedia blogMomentMedia=new BlogMomentMedia();
            blogMomentMedia.setMomentId(momentId);
            blogMomentMedia.setMediaUrl(media);
            blogMomentMedia.setMediaType(1);
            blogMomentMedia.setSortOrder(2);
            blogMomentMediaList.add(blogMomentMedia);
        });
        blogMomentMediaDao.saveBatch(blogMomentMediaList);//把图片和视频插入数据库
    }

    @Override
    public void deleteBlog(Long uid,DeleteBlogReq deleteBlogReq) {//删除动态
        BlogMoment moment=blogMomentDao.selectUId(deleteBlogReq.getMomentId());
        if(uid.equals(moment.getUserId())){
            blogMomentDao.deleteBlog(deleteBlogReq.getMomentId());
        }else {
            throw new BusinessException("无删除权限");
        }

    }

    @Override
    public void updateRevise(Long uid, UpdateReviseReq updateReviseReq) {
        BlogMoment moment=blogMomentDao.selectUId(updateReviseReq.getMomentId());
        if(uid.equals(moment.getUserId())){
            blogMomentDao.updateRevise(updateReviseReq.getMomentId(),updateReviseReq.getVisibility());
        }else {
            throw new BusinessException("无修改权限");
        }
    }

    @Override
    public CursorPageBaseResp<BlogListResp> getBlogList(Long uid, CursorPageBaseReq request) {
        CursorPageBaseResp<BlogTimeline> blogList=blogTimelineDao.getBlogPage(uid,request);
        List<BlogTimeline> blogTimelines=blogList.getList();
        List<BlogListResp> blogListRespList=new ArrayList<>();
        List<Long> blogIds=blogTimelines.stream().map(BlogTimeline::getMomentId).collect(Collectors.toList());
        blogIds.forEach((blogId)->{
            BlogMoment blogMoment=blogMomentDao.getById(blogId);
            List<BlogMomentMedia> blogMomentMediaList=blogMomentMediaDao.getBlogUrls(blogMoment.getId());
            List<String> urls=blogMomentMediaList.stream().map(BlogMomentMedia::getMediaUrl).collect(Collectors.toList());
            List<BlogComment> blogComments=blogCommentDao.getBlogComments(blogMoment.getId());
            List<MyComment> myComments=new ArrayList<>();
            blogComments.forEach((blogComment)->{
                MyComment myComment=new MyComment();
                if(blogComment.getParentCommentId()==null){
                    myComment.setId(blogComment.getId());
                    myComment.setUid1(blogComment.getUserId());
                    myComment.setUid2(null);
                    myComment.setContent(blogComment.getContent());
                    myComment.setTime(blogComment.getCreatedAt());
                }else {
                    myComment.setId(blogComment.getId());
                    myComment.setUid1(blogComment.getUserId());
                    BlogComment blogComment1=blogCommentDao.getById(blogComment.getParentCommentId());
                    if(blogComment1!=null){
                        myComment.setUid2(blogComment1.getUserId());
                    }
                    myComment.setContent(blogComment.getContent());
                    myComment.setTime(blogComment.getCreatedAt());
                }
                myComments.add(myComment);
            });
            Integer starCount=blogLikeDao.getStarCount(blogMoment.getId());
            BlogListResp blogListResp=BlogListResp
                    .builder()
                    .id(blogMoment.getId())
                    .uid(blogMoment.getUserId())
                    .content(blogMoment.getContent())
                    .starNum(starCount)
                    .commentNum(blogComments.size())
                    .time(blogMoment.getCreateTime())
                    .urlList(urls)
                    .comments(myComments).build();
            blogListRespList.add(blogListResp);
        });
        return CursorPageBaseResp.init(blogList,blogListRespList);
    }

    @Override
    public CursorPageBaseResp<BlogListResp> getMyBlogList(Long uid,CursorPageBaseReq request) {
        CursorPageBaseResp<BlogMoment> myBlogList=blogMomentDao.getMyBlogPage(uid,request);
        List<BlogListResp> blogListRespList=new ArrayList<>();
        List<BlogMoment> moments=myBlogList.getList();
        moments.forEach((moment)->{
            List<BlogMomentMedia> blogMomentMediaList=blogMomentMediaDao.getBlogUrls(moment.getId());
            List<String> urls=blogMomentMediaList.stream().map(BlogMomentMedia::getMediaUrl).collect(Collectors.toList());
            List<BlogComment> blogComments=blogCommentDao.getBlogComments(moment.getId());
            List<MyComment> myComments=new ArrayList<>();
            blogComments.forEach((blogComment)->{
                MyComment myComment=new MyComment();
                if(blogComment.getParentCommentId()==null){
                    myComment.setId(blogComment.getId());
                    myComment.setUid1(blogComment.getUserId());
                    myComment.setUid2(null);
                    myComment.setContent(blogComment.getContent());
                    myComment.setTime(blogComment.getCreatedAt());
                }else {
                    myComment.setId(blogComment.getId());
                    myComment.setUid1(blogComment.getUserId());
                    BlogComment blogComment1=blogCommentDao.getById(blogComment.getParentCommentId());
                    if(blogComment1!=null){
                        myComment.setUid2(blogComment1.getUserId());
                    }
                    myComment.setContent(blogComment.getContent());
                    myComment.setTime(blogComment.getCreatedAt());
                }
                myComments.add(myComment);
            });
            Integer starCount=blogLikeDao.getStarCount(moment.getId());
            BlogListResp blogListResp=BlogListResp
                    .builder()
                    .id(moment.getId())
                    .uid(moment.getUserId())
                    .content(moment.getContent())
                    .starNum(starCount)
                    .visibility(BlogVisibilityEnum.getDescByType(moment.getVisibility()))
                    .commentNum(blogComments.size())
                    .time(moment.getCreateTime())
                    .urlList(urls)
                    .comments(myComments).build();
            blogListRespList.add(blogListResp);
        });
        return CursorPageBaseResp.init(myBlogList,blogListRespList);
    }
}
