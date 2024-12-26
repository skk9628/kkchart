package com.skk.common.user.service.impl;

import com.skk.common.common.annotation.RedissonLock;
import com.skk.common.common.domain.vo.req.BlackReq;
import com.skk.common.common.event.UserBlackEvent;
import com.skk.common.user.dao.BlackDao;
import com.skk.common.user.domain.dto.ItemInfoDTO;
import com.skk.common.user.domain.dto.SummeryInfoDTO;
import com.skk.common.user.domain.entity.Black;
import com.skk.common.user.domain.enums.BlackTypeEnum;
import com.skk.common.user.domain.vo.req.ItemInfoReq;
import com.skk.common.user.domain.vo.req.ModifyNameReq;
import com.skk.common.common.event.UserRegisterEvent;
import com.skk.common.common.utils.AssertUtil;
import com.skk.common.user.dao.ItemConfigDao;
import com.skk.common.user.dao.UserBackpackDao;
import com.skk.common.user.dao.UserDao;
import com.skk.common.user.domain.entity.ItemConfig;
import com.skk.common.user.domain.entity.User;
import com.skk.common.user.domain.entity.UserBackpack;
import com.skk.common.user.domain.enums.ItemEnum;
import com.skk.common.user.domain.enums.ItemTypeEnum;
import com.skk.common.user.domain.vo.req.SummeryInfoReq;
import com.skk.common.user.domain.vo.req.WearingBadgeReq;
import com.skk.common.user.domain.vo.resp.BadgeResp;
import com.skk.common.user.domain.vo.resp.UserInfoResp;
import com.skk.common.user.service.UserService;
import com.skk.common.user.service.cache.ItemCache;
import com.skk.common.user.service.cache.UserCache;
import com.skk.common.user.service.cache.UserSummaryCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.skk.common.user.service.adapter.UserAdapter;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserDao userDao;

    @Autowired
    private ItemCache itemCache;

    @Autowired
    private UserBackpackDao userBackpackDao;

    @Autowired
    private ItemConfigDao itemConfigDao;

    @Autowired
    private BlackDao blackDao;

    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;//事件监听


    @Autowired
    private UserCache userCache;

    @Autowired
    private UserSummaryCache userSummaryCache;

    @Override
    @Transactional
    public void register(User userInsert) {
        userDao.save(userInsert);
        //发布事件
        applicationEventPublisher.publishEvent(new UserRegisterEvent(this,userInsert));//
        //todo 用户注册的事件
    }


        public UserInfoResp getUserInfo(Long uid) {
        User user=userDao.getById(uid);
        Integer countByValidItemId = userBackpackDao.getCountByValidItemId(uid, ItemEnum.MODIFY_NAME_CARD.getId());
        return UserAdapter.buildUserInfoResp(user, countByValidItemId);

    }

    @Override
    public void black(BlackReq req) {  //实现拉黑
        Long uid=req.getUid();
        Black blackUser=new Black();
        blackUser.setType(BlackTypeEnum.UID.getType());
        blackUser.setTarget(uid.toString());
        blackDao.save(blackUser);//拉黑uid，也可以实现拉黑ip，但是现在我不想做了，反正也不着急，嘿嘿嘿嘿嘿
        User user=userDao.getById(uid);
        applicationEventPublisher.publishEvent(new UserBlackEvent(this,user));
    }






    @Override
    @Transactional(rollbackFor = Exception.class)
    @RedissonLock(key = "#uid")
    public void modifyName(Long uid, ModifyNameReq req) {
        //判断名字是不是重复
        String newName = req.getName();
//        AssertUtil.isFalse(sensitiveWordBs.hasSensitiveWord(newName), "名字中包含敏感词，请重新输入"); // 判断名字中有没有敏感词
        User oldUser = userDao.getByName(newName);
        AssertUtil.isEmpty(oldUser, "名字已经被抢占了，请换一个哦~~");
        //判断改名卡够不够
        UserBackpack firstValidItem = userBackpackDao.getFirstValidItem(uid, ItemEnum.MODIFY_NAME_CARD.getId());
        AssertUtil.isNotEmpty(firstValidItem, "改名次数不够了，等后续活动送改名卡哦");
        //使用改名卡
        boolean useSuccess = userBackpackDao.invalidItem(firstValidItem.getId());
        if (useSuccess) {//用乐观锁，就不用分布式锁了
            //改名
            userDao.modifyName(uid, req.getName());
            //删除缓存
            userCache.userInfoChange(uid);
        }
    }

    @Override
    public List<BadgeResp> badges(Long uid) {
        //查询所有徽章
        List<ItemConfig> itemConfigs = itemCache.getByType(ItemTypeEnum.BADGE.getType());
        //查询用户拥有的徽章
        List<UserBackpack> backpacks = userBackpackDao.getByItemIds(uid, itemConfigs.stream().map(ItemConfig::getId).collect(Collectors.toList()));
        //查询用户当前佩戴的标签
        User user = userDao.getById(uid);
        return UserAdapter.buildBadgeResp(itemConfigs, backpacks, user);
    }



    @Override
    public void wearingBadge(Long uid, WearingBadgeReq req) {
        //确保有这个徽章
        UserBackpack firstValidItem = userBackpackDao.getFirstValidItem(uid, req.getBadgeId());
        AssertUtil.isNotEmpty(firstValidItem, "您没有这个徽章哦，快去达成条件获取吧");
        //确保物品类型是徽章
        ItemConfig itemConfig = itemConfigDao.getById(firstValidItem.getItemId());
        AssertUtil.equal(itemConfig.getType(), ItemTypeEnum.BADGE.getType(), "该徽章不可佩戴");
        //佩戴徽章
        userDao.wearingBadge(uid, req.getBadgeId());
        //删除用户缓存
        userCache.userInfoChange(uid);
    }


    /*
    * 懒加载，获取用户信息
    * */

    @Override
    public List<SummeryInfoDTO> getSummeryUserInfo(SummeryInfoReq req) {
        //需要前端同步的uid
        List<Long> uidList = getNeedSyncUidList(req.getReqList());
        //加载用户信息
        Map<Long, SummeryInfoDTO> batch = userSummaryCache.getBatch(uidList);  //获取用户需要更新的信息
        return req.getReqList()
                .stream()
                .map(a -> batch.containsKey(a.getUid()) ? batch.get(a.getUid()) : SummeryInfoDTO.skip(a.getUid()))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    /*
    * 懒加载，获取徽章*/
    @Override
    public List<ItemInfoDTO> getItemInfo(ItemInfoReq req) {//简单做，更新时间可判断被修改
        return req.getReqList().stream().map(a -> {
            ItemConfig itemConfig = itemCache.getById(a.getItemId());
            if (Objects.nonNull(a.getLastModifyTime()) && a.getLastModifyTime() >= itemConfig.getUpdateTime().getTime()) {
                return ItemInfoDTO.skip(a.getItemId());
            }
            ItemInfoDTO dto = new ItemInfoDTO();
            dto.setItemId(itemConfig.getId());
            dto.setImg(itemConfig.getImg());
            dto.setDescribe(itemConfig.getDescribe());
            return dto;
        }).collect(Collectors.toList());
    }

    private List<Long> getNeedSyncUidList(List<SummeryInfoReq.infoReq> reqList) {//返回需要更新的uid列表
        List<Long> needSyncUidList = new ArrayList<>();
        List<Long> userModifyTime = userCache.getUserModifyTime(reqList.stream().map(SummeryInfoReq.infoReq::getUid).collect(Collectors.toList()));
        for (int i = 0; i < reqList.size(); i++) {
            SummeryInfoReq.infoReq infoReq = reqList.get(i);
            Long modifyTime = userModifyTime.get(i);
            if (Objects.isNull(infoReq.getLastModifyTime()) || (Objects.nonNull(modifyTime) && modifyTime > infoReq.getLastModifyTime())) {
                needSyncUidList.add(infoReq.getUid());
            }
        }
        return needSyncUidList;
    }
}
