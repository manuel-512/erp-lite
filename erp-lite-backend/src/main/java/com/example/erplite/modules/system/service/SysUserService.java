package com.example.erplite.modules.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.erplite.modules.system.entity.SysUser;

public interface SysUserService extends IService<SysUser> {
    SysUser getByUsername(String username);
}
