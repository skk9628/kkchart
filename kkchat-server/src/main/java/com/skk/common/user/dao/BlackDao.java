package com.skk.common.user.dao;

import com.baomidou.mybatisplus.extension.service.IService;
import com.skk.common.user.domain.entity.Black;
import com.skk.common.user.mapper.BlackMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 黑名单 服务实现类
 * </p>
 *
 * @author <a href="https://github.com/zongzibinbin">skk</a>
 * @since 2024-12-18
 */
@Service
public class BlackDao extends ServiceImpl<BlackMapper, Black> {

}
