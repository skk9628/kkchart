package com.skk.common;

import com.skk.common.common.utils.JwtUtils;
import com.skk.common.common.utils.RedisUtils;
import com.skk.common.user.dao.UserDao;
import com.skk.common.user.domain.entity.User;
import lombok.val;
import me.chanjar.weixin.common.error.WxErrorException;
import me.chanjar.weixin.mp.api.WxMpService;
import me.chanjar.weixin.mp.bean.result.WxMpQrCodeTicket;
import org.apache.commons.lang3.StringUtils;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Objects;

@SpringBootTest
@RunWith(SpringRunner.class)
public class DaoTest {
  @Autowired
  private WxMpService wxMpService;
  @Autowired
  JwtUtils jwtUtils;
  @Autowired
  private RedisTemplate redisTemplate;
  @Autowired
  RedissonClient redissonClient;

  @Autowired
  private StringRedisTemplate stringRedisTemplate;

  @Test
  public void test() throws WxErrorException {
      WxMpQrCodeTicket wxMpQrCodeTicket=wxMpService.getQrcodeService().qrCodeCreateTmpTicket(1,100000);
      String url = wxMpQrCodeTicket.getUrl();
      System.out.println(url);
  }


  @Test
  public void jwt(){
     String jwt = jwtUtils.createToken(1L);
      String jwt2 = jwtUtils.createToken(2L);

      System.out.println("jwt1="+jwt+"=========="+"jwt2="+jwt2);

  }
   @Test
    public void redis(){
       stringRedisTemplate.opsForValue().set("name","卷心菜");
       String name=stringRedisTemplate.opsForValue().get("name");
       System.out.println(name);

    }

    @Test
    public void redisson(){
        String TOKEN="eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJ1aWQiOjExMDAyLCJjcmVhdGVUaW1lIjoxNzMzODQyMzcyfQ.7vCYJVCi3p4FeaDhMSK9nZ0G90Tao2cD6sR90TW9tcg";
        Long uid=jwtUtils.getUidOrNull(TOKEN);
        System.out.println(uid);
    }
}
