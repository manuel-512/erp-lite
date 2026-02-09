package com.example.erplite.modules.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.erplite.modules.system.entity.SysRole;
import com.example.erplite.modules.system.entity.SysUser;
import com.example.erplite.modules.system.mapper.SysUserMapper;
import com.example.erplite.modules.system.service.SysUserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {

    @Override
    public SysUser getByUsername(String username) {
        return getOne(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUsername, username));
    }

    @Override
    public List<SysRole> getUserRoles(Long userId) {
        return baseMapper.getRolesByUserId(userId);
    }

    @Override
    public List<String> getUserPermissions(Long userId) {
        return baseMapper.getPermissionsByUserId(userId);
    }
}
