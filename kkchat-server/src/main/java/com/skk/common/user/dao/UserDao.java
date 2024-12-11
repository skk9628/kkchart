package com.skk.common.user.dao;

import com.skk.common.user.domain.entity.User;
import com.skk.common.user.mapper.UserMapper;
import com.skk.common.user.service.IUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 用户表 服务实现类
 * </p>
 *
 * @author <a href="https://github.com/zongzibinbin">skk</a>
 * @since 2024-12-06
 */
@Service
public class UserDao extends ServiceImpl<UserMapper, User> {

    public User getByOpenId(String openId){
        return lambdaQuery()
                .eq(User::getOpenId, openId)
                .one();
    }
}
