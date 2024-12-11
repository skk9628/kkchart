package com.skk.common.user.service.impl;

import com.skk.common.user.dao.UserDao;
import com.skk.common.user.domain.entity.User;
import com.skk.common.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserDao userDao;
    @Override
    @Transactional
    public void register(User userInsert) {
        userDao.save(userInsert);
        //todo 用户注册的事件
    }
}
