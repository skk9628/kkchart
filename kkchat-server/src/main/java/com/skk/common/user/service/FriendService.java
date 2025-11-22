package com.skk.common.user.service;


import com.skk.common.common.domain.vo.req.CursorPageBaseReq;
import com.skk.common.common.domain.vo.req.PageBaseReq;
import com.skk.common.common.domain.vo.resp.CursorPageBaseResp;
import com.skk.common.common.domain.vo.resp.PageBaseResp;
import com.skk.common.user.domain.vo.req.FriendApplyReq;
import com.skk.common.user.domain.vo.req.FriendApproveReq;
import com.skk.common.user.domain.vo.req.FriendCheckReq;
import com.skk.common.user.domain.vo.resp.FriendApplyResp;
import com.skk.common.user.domain.vo.resp.FriendCheckResp;
import com.skk.common.user.domain.vo.resp.FriendResp;
import com.skk.common.user.domain.vo.resp.FriendUnreadResp;
/**
 * @author : limeng
 * @description : 好友
 * @date : 2023/07/19
 */
public interface FriendService {

    /**
     * 检查
     * 检查是否是自己好友
     *
     * @param request 请求
     * @param uid     uid
     * @return {@link FriendCheckResp}
     */
    FriendCheckResp check(Long uid, FriendCheckReq request);

    /**
     * 应用
     * 申请好友
     *
     * @param request 请求
     * @param uid     uid
     */
    void apply(Long uid, FriendApplyReq request);

    /**
     * 分页查询好友申请
     *
     * @param request 请求
     * @return {@link PageBaseResp}<{@link FriendApplyResp}>
     */
    PageBaseResp<FriendApplyResp> pageApplyFriend(Long uid, PageBaseReq request);

    /**
     * 申请未读数
     *
     * @return {@link FriendUnreadResp}
     */
    FriendUnreadResp unread(Long uid);

    /**
     * 同意好友申请
     *
     * @param uid     uid
     * @param request 请求
     */
    void applyApprove(Long uid, FriendApproveReq request);

    /**
     * 删除好友
     *
     * @param uid       uid
     * @param friendUid 朋友uid
     */
    void deleteFriend(Long uid, Long friendUid);


    /**
     * 获取好友列表
    * */
    CursorPageBaseResp<FriendResp> friendList(Long uid, CursorPageBaseReq request);


    /**
     * 获取特别关心好友列表
     * */
    CursorPageBaseResp<FriendResp> BestFriendList(Long uid, CursorPageBaseReq request);
}
