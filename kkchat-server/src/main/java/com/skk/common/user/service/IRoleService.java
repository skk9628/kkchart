package com.skk.common.user.service;

import com.skk.common.user.domain.entity.Role;
import com.baomidou.mybatisplus.extension.service.IService;
import com.skk.common.user.domain.enums.RoleEnum;

/**
 * <p>
 * 角色表 服务类
 * </p>
 *
 * @author <a href="https://github.com/zongzibinbin">skk</a>
 * @since 2024-12-18
 */
public interface IRoleService {

    /**
     * 是否有某个权限，临时做法
     *
     * @return
     */
    boolean hasPower(Long uid, RoleEnum roleEnum);

}
