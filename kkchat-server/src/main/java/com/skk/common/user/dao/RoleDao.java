package com.skk.common.user.dao;

import com.skk.common.user.domain.entity.Role;
import com.skk.common.user.mapper.RoleMapper;
import com.skk.common.user.service.IRoleService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 角色表 服务实现类
 * </p>
 *
 * @author <a href="https://github.com/zongzibinbin">skk</a>
 * @since 2024-12-18
 */
@Service
public class RoleDao extends ServiceImpl<RoleMapper, Role> {

}
