package com.skk.common.user.controller;


import com.skk.common.common.domain.vo.req.BlackReq;
import com.skk.common.user.domain.dto.ItemInfoDTO;
import com.skk.common.user.domain.dto.SummeryInfoDTO;
import com.skk.common.user.domain.vo.req.ItemInfoReq;
import com.skk.common.user.domain.vo.req.ModifyNameReq;
import com.skk.common.common.event.UserOnlineEvent;
import com.skk.common.common.utils.AssertUtil;
import com.skk.common.user.dao.UserDao;
import com.skk.common.user.domain.entity.IpInfo;
import com.skk.common.user.domain.entity.User;
import com.skk.common.user.domain.enums.RoleEnum;
import com.skk.common.user.domain.vo.req.SummeryInfoReq;
import com.skk.common.user.domain.vo.req.WearingBadgeReq;
import com.skk.common.common.domain.vo.resp.ApiResult;
import com.skk.common.common.utils.RequestHolder;
import com.skk.common.user.domain.vo.resp.BadgeResp;
import com.skk.common.user.domain.vo.resp.UserInfoResp;
import com.skk.common.user.service.IRoleService;
import com.skk.common.user.service.LoginService;
import com.skk.common.user.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 用户表 前端控制器
 * </p>
 *
 * @author <a href="https://github.com/zongzibinbin">skk</a>
 * @since 2024-12-06
 */
@RestController
@RequestMapping("/capi/user")
@Api(tags = "用户相关接口")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private LoginService loginService;
    @Autowired
    private UserDao userDao;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    @Autowired
    private IRoleService iRoleService;
    @GetMapping("/userInfo")
    @ApiOperation("获取用户信息")
    public ApiResult<UserInfoResp> getUserInfo(){
       return ApiResult.success(userService.getUserInfo(RequestHolder.get().getUid()));
    }

    @PutMapping("/register")
    public ApiResult<Void> register(){
        User user=User.builder().id(300000L).name("skk55555").sex(0).openId("555559999").build();
        userService.register(user);
        return ApiResult.success();
    }

    @PutMapping("/test")
    @ApiOperation("测试websocket的接口")
    public ApiResult<Void> test(){
        String token="eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJ1aWQiOjEwMDI5LCJjcmVhdGVUaW1lIjoxNzM0MzU4Nzc0fQ.kRVP0S1-yYrGsCBGmu78O_sN0KlL5BzDMDRO_QZv75o";
        System.out.println("token:"+token);
        Long validUid = loginService.getValidUid(token);
        System.out.println("Uid;"+validUid);
        if(Objects.nonNull(validUid)){
            User user=userDao.getById(validUid);
            user.setLastOptTime(new Date());
            //设置ip信息
            IpInfo ipInfo=new IpInfo();
            user.refreshIp("113.90.36.126");
            //todo 用户上线成功的事件,发布用户上线的事件
            applicationEventPublisher.publishEvent(new UserOnlineEvent(this,user));
        }else{
            System.out.println("Uid为空，请核实后重试");
        }
        return ApiResult.success();
    }


    @PutMapping("/name")
    @ApiOperation("修改用户名")
    public ApiResult<Void> modifyName(@Valid @RequestBody ModifyNameReq req) {
        userService.modifyName(RequestHolder.get().getUid(), req);
        return ApiResult.success();
    }

    @GetMapping("/badges")
    @ApiOperation("可选徽章预览")
    public ApiResult<List<BadgeResp>> badges() {
        return ApiResult.success(userService.badges(RequestHolder.get().getUid()));
    }

    @PutMapping("/badge")
    @ApiOperation("佩戴徽章")
    public ApiResult<Void> wearingBadge(@Valid @RequestBody WearingBadgeReq req) {
        userService.wearingBadge(RequestHolder.get().getUid(), req);
        return ApiResult.success();
    }
//
    @PutMapping("/black")
    @ApiOperation("拉黑用户")
    public ApiResult<Void> black(@Valid @RequestBody BlackReq req) {
        Long uid = RequestHolder.get().getUid();
        boolean hasPower = iRoleService.hasPower(uid, RoleEnum.ADMIN);
        AssertUtil.isTrue(hasPower, "没有权限");
        userService.black(req);
        return ApiResult.success();
    }


    @PostMapping("/public/summary/userInfo/batch")
    @ApiOperation("用户聚合信息-返回的代表需要刷新的")
    public ApiResult<List<SummeryInfoDTO>> getSummeryUserInfo(@Valid @RequestBody SummeryInfoReq req) {
        return ApiResult.success(userService.getSummeryUserInfo(req));
    }

    @PostMapping("/public/badges/batch")
    @ApiOperation("徽章聚合信息-返回的代表需要刷新的")
    public ApiResult<List<ItemInfoDTO>> getItemInfo(@Valid @RequestBody ItemInfoReq req) {
        return ApiResult.success(userService.getItemInfo(req));
    }


    @GetMapping("/uid")
    @ApiOperation("获取用户id")
    public ApiResult<Long> getUid() {
        Long uid = RequestHolder.get().getUid();
        return ApiResult.success(uid);
    }


}

