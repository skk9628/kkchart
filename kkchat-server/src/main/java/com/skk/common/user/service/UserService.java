package com.skk.common.user.service;

import com.skk.common.common.domain.vo.req.BlackReq;
import com.skk.common.user.domain.dto.ItemInfoDTO;
import com.skk.common.user.domain.dto.SummeryInfoDTO;
import com.skk.common.user.domain.entity.User;
import com.skk.common.user.domain.vo.req.ItemInfoReq;
import com.skk.common.user.domain.vo.req.SummeryInfoReq;
import com.skk.common.user.domain.vo.req.WearingBadgeReq;
import com.skk.common.user.domain.vo.resp.BadgeResp;
import com.skk.common.user.domain.vo.resp.UserInfoResp;
import com.skk.common.user.domain.vo.req.ModifyNameReq;

import javax.validation.Valid;
import java.util.List;

public interface UserService {


    void register(User userInsert);

    UserInfoResp getUserInfo(Long uid);

    /**
     * 修改用户名
     *
     * @param uid
     * @param req
     */
    void modifyName(Long uid, ModifyNameReq req);

    /**
     * 用户徽章列表
     *
     * @param uid
     */
    List<BadgeResp> badges(Long uid);

    /**
     * 佩戴徽章
     *
     * @param uid
     * @param req
     */
    void wearingBadge(Long uid, WearingBadgeReq req);

//    /**
//     * 用户注册，需要获得id
//     *
//     * @param user
//     */
//    void register(User user);
//
//    void black(BlackReq req);

    /**
     * 获取用户汇总信息
     *
     * @param req
     * @return
     */
    List<SummeryInfoDTO> getSummeryUserInfo(SummeryInfoReq req);

    List<ItemInfoDTO> getItemInfo(ItemInfoReq req);

    void black(@Valid BlackReq req);
}
