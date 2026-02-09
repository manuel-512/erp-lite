package com.example.erplite.modules.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.erplite.modules.system.entity.SysRole;
import com.example.erplite.modules.system.entity.SysUser;

import java.util.List;

public interface SysUserService extends IService<SysUser> {
    SysUser getByUsername(String username);

    /**
     * 获取用户的所有角色
     */
    List<SysRole> getUserRoles(Long userId);

    /**
     * 获取用户的所有权限标识
     */
    List<String> getUserPermissions(Long userId);
}
