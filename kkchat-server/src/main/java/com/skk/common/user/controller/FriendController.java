package com.skk.common.user.controller;


import com.skk.common.common.domain.vo.req.CursorPageBaseReq;
import com.skk.common.common.domain.vo.req.PageBaseReq;
import com.skk.common.common.domain.vo.resp.ApiResult;
import com.skk.common.common.domain.vo.resp.CursorPageBaseResp;
import com.skk.common.common.domain.vo.resp.PageBaseResp;
import com.skk.common.common.utils.RequestHolder;
import com.skk.common.user.domain.vo.req.FriendApplyReq;
import com.skk.common.user.domain.vo.req.FriendApproveReq;
import com.skk.common.user.domain.vo.req.FriendCheckReq;
import com.skk.common.user.domain.vo.req.FriendDeleteReq;
import com.skk.common.user.domain.vo.resp.FriendApplyResp;
import com.skk.common.user.domain.vo.resp.FriendCheckResp;
import com.skk.common.user.domain.vo.resp.FriendResp;
import com.skk.common.user.domain.vo.resp.FriendUnreadResp;
import com.skk.common.user.service.FriendService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

/**
 * <p>
 * 好友相关接口
 * </p>
 */
@RestController
@RequestMapping("/capi/user/friend")
@Api(tags = "好友相关接口")
@Slf4j
public class FriendController {
    @Resource
    private FriendService friendService;

    @GetMapping("/check")
    @ApiOperation("批量判断是否是自己好友")
    public ApiResult<FriendCheckResp> check(@Valid FriendCheckReq request) {
        Long uid = RequestHolder.get().getUid();
        return ApiResult.success(friendService.check(uid, request));
    }

    @PostMapping("/apply")
    @ApiOperation("申请好友")
    public ApiResult<Void> apply(@Valid @RequestBody FriendApplyReq request) {
        Long uid = RequestHolder.get().getUid();
        friendService.apply(uid, request);
        return ApiResult.success();
    }

    @DeleteMapping()
    @ApiOperation("删除好友")
    public ApiResult<Void> delete(@Valid @RequestBody FriendDeleteReq request) {
        Long uid = RequestHolder.get().getUid();
        friendService.deleteFriend(uid, request.getTargetUid());
        return ApiResult.success();
    }



    @GetMapping("/apply/page")
    @ApiOperation("好友申请列表")
    public ApiResult<PageBaseResp<FriendApplyResp>> page(@Valid PageBaseReq request) {
        Long uid = RequestHolder.get().getUid();
        return ApiResult.success(friendService.pageApplyFriend(uid, request));
    }

    @GetMapping("/apply/unread")
    @ApiOperation("申请未读数")
    public ApiResult<FriendUnreadResp> unread() {
        Long uid = RequestHolder.get().getUid();
        return ApiResult.success(friendService.unread(uid));
    }

    @PutMapping("/apply")
    @ApiOperation("审批同意")
    public ApiResult<Void> applyApprove(@Valid @RequestBody FriendApproveReq request) {
        friendService.applyApprove(RequestHolder.get().getUid(), request);
        return ApiResult.success();
    }

    @GetMapping("/page")
    @ApiOperation("联系人列表")
    public ApiResult<CursorPageBaseResp<FriendResp>> friendList(@Valid CursorPageBaseReq request) {
        Long uid = RequestHolder.get().getUid();
        return ApiResult.success(friendService.friendList(uid, request));
    }

    @GetMapping("/bestFriend")
    @ApiOperation("特别关心列表")
    public ApiResult<CursorPageBaseResp<FriendResp>> bestFriendList(@Valid CursorPageBaseReq request){
        Long uid = RequestHolder.get().getUid();
        return ApiResult.success(friendService.BestFriendList(uid, request));
    }


}

