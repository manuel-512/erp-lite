package com.example.erplite.security;

import com.example.erplite.modules.system.entity.SysRole;
import com.example.erplite.modules.system.entity.SysUser;
import com.example.erplite.modules.system.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private SysUserService sysUserService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        SysUser sysUser = sysUserService.getByUsername(username);
        if (sysUser == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }

        // 加载用户角色
        List<SysRole> roles = sysUserService.getUserRoles(sysUser.getId());

        // 加载用户权限标识
        List<String> permissions = sysUserService.getUserPermissions(sysUser.getId());

        // 转换为 GrantedAuthority
        List<GrantedAuthority> authorities = new ArrayList<>();

        // 添加角色 (角色代码已带 ROLE_ 前缀)
        for (SysRole role : roles) {
            authorities.add(new SimpleGrantedAuthority(role.getRoleCode()));
        }

        // 添加权限标识 (如: system:user:add)
        for (String permission : permissions) {
            authorities.add(new SimpleGrantedAuthority(permission));
        }

        return new User(sysUser.getUsername(), sysUser.getPassword(), authorities);
    }
}
