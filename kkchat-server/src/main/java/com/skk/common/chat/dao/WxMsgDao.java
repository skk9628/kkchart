package com.skk.common.chat.dao;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.skk.common.chat.domain.entity.WxMsg;
import com.skk.common.chat.mapper.WxMsgMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 微信消息表 服务实现类
 * </p>
 *
 * @author <a href="https://github.com/zongzibinbin">abin</a>
 * @since 2023-05-16
 */
@Service
@Slf4j
public class WxMsgDao extends ServiceImpl<WxMsgMapper, WxMsg> {

}
