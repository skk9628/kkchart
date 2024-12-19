package com.skk.common;

import com.skk.common.user.domain.vo.req.ModifyNameReq;
import com.skk.common.common.utils.JwtUtils;
import com.skk.common.common.utils.SpElUtils;
import com.skk.common.user.domain.enums.IdempotentEnum;
import com.skk.common.user.domain.enums.ItemEnum;
import com.skk.common.user.service.IUserBackpackService;
import com.skk.common.user.service.LoginService;
import com.skk.common.user.service.UserService;
import me.chanjar.weixin.common.error.WxErrorException;
import me.chanjar.weixin.mp.api.WxMpService;
import me.chanjar.weixin.mp.bean.result.WxMpQrCodeTicket;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.test.context.junit4.SpringRunner;

import java.lang.reflect.Method;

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

  @Autowired
  private LoginService loginService;
  @Autowired
  private IUserBackpackService iUserBackpackService;

  private Long UID=(long)10029;

  @Test
  public void test() throws WxErrorException {
      WxMpQrCodeTicket wxMpQrCodeTicket=wxMpService.getQrcodeService().qrCodeCreateTmpTicket(1,100000);
      String url = wxMpQrCodeTicket.getUrl();
      System.out.println(url);
  }



  @Test
  public void createJWT(){
      String jwt=loginService.login(10029L);
      System.out.println(jwt);
  }

  @Test
  public void jwt(){
     String jwt = jwtUtils.createToken(10029L);

      System.out.println("jwt1="+jwt);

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


    @Test
    public void interceptorTest() throws NoSuchMethodException {

        Method modifyName=UserService.class.getMethod("modifyName", Long.class, ModifyNameReq.class);
        SpElUtils.parseSpEl(modifyName,new Object[]{10028,"skk"},"#uid");
        System.out.println();

    }


    @Test
     public void acquireItem() throws Throwable {
      iUserBackpackService.acquireItem(UID, ItemEnum.PLANET.getId(), IdempotentEnum.UID,10029+"");
     }

     public static void test01() throws NoSuchMethodException {

     }



    String token="Bearer eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJ1aWQiOjEwMDI5LCJjcmVhdGVUaW1lIjoxNzMzOTI5NDQ3fQ.kV3WzeS3KW9oVE-4pEVYVC9pNENXn0K4Xn1cLDtLw7E";
}
