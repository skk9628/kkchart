package com.skk.common.user.service.impl;

import com.skk.common.common.constant.RedisKey;
import com.skk.common.common.utils.JwtUtils;
import com.skk.common.common.utils.RedisUtils;
import com.skk.common.user.service.LoginService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@Service
public class LoginServiceImpl implements LoginService {
    public static final int TIME = 3;
    public static final int TOKEN_NEW_DAYS= 1;
    @Autowired
    private JwtUtils jwtUtils;

    ThreadPoolExecutor executor;
    @Override
    public boolean verify(String token) {
        return false;
    }

    @Override
    @Async
    public void renewalTokenIfNecessary(String token) {

         Long uid=getValidUid(token);
         String userTokenKey=getUserTokenKey(uid);
         Long expireDay=RedisUtils.getExpire(userTokenKey,TimeUnit.DAYS);
         if(expireDay==2){
             return;
         }
         if(expireDay<TOKEN_NEW_DAYS){
             RedisUtils.expire(getUserTokenKey(uid),TIME,TimeUnit.DAYS);
         }

    }

    @Override
    public String login(Long uid) {
        String token=jwtUtils.createToken(uid);
         RedisUtils.set(getUserTokenKey(uid),token,TIME, TimeUnit.DAYS);
        return token;
    }

    @Override
    public Long getValidUid(String token) {
        String TOKEN="eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJ1aWQiOjExMDAyLCJjcmVhdGVUaW1lIjoxNzMzODQyMzcyfQ.7vCYJVCi3p4FeaDhMSK9nZ0G90Tao2cD6sR90TW9tcg";
        Long uid=jwtUtils.getUidOrNull(token);
        if(Objects.isNull(uid)){
            return null;
        }
        String olderToken=RedisUtils.get(getUserTokenKey(uid));
        if(StringUtils.isBlank(olderToken)){
            return null;
        }
        return Objects.equals(olderToken,token)?uid:null;
    }

    private String getUserTokenKey(Long uid){
        return RedisKey.getKey(RedisKey.USER_TOKEN_STRING,uid);
    }
}
