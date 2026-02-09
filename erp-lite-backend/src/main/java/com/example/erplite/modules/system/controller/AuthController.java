package com.example.erplite.modules.system.controller;

import com.example.erplite.common.result.Result;
import com.example.erplite.modules.system.dto.JwtResponse;
import com.example.erplite.modules.system.dto.LoginDto;
import com.example.erplite.modules.system.dto.RegisterDto;
import com.example.erplite.modules.system.dto.ResetPasswordDto;
import com.example.erplite.modules.system.entity.SysRole;
import com.example.erplite.modules.system.entity.SysUser;
import com.example.erplite.security.JwtUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "认证接口", description = "登录、注册、密码重置等认证相关接口")
public class AuthController {

        @Autowired
        private AuthenticationManager authenticationManager;

        @Autowired
        private JwtUtils jwtUtils;

        @Autowired
        private com.example.erplite.modules.system.service.SysUserService sysUserService;

        @Autowired
        private com.example.erplite.modules.system.mapper.SysUserRoleMapper sysUserRoleMapper;

        @Autowired
        private PasswordEncoder passwordEncoder;

        @PostMapping("/login")
        @Operation(summary = "用户登录", description = "使用用户名和密码登录")
        public Result<JwtResponse> login(@RequestBody LoginDto loginDto) {
                Authentication authentication = authenticationManager.authenticate(
                                new UsernamePasswordAuthenticationToken(loginDto.getUsername(),
                                                loginDto.getPassword()));

                SecurityContextHolder.getContext().setAuthentication(authentication);
                String jwt = jwtUtils.generateToken(loginDto.getUsername());

                // Get User Detail
                SysUser user = sysUserService.getByUsername(loginDto.getUsername());

                if (user == null) {
                        return Result.error(401, "User details not found");
                }

                // 获取用户的实际角色
                List<SysRole> roles = sysUserService.getUserRoles(user.getId());
                String role = roles.isEmpty() ? "ROLE_USER" : roles.get(0).getRoleCode();

                return Result.success(new JwtResponse(jwt, loginDto.getUsername(), user.getId(), role));
        }

        @PostMapping("/register")
        @Operation(summary = "用户注册", description = "注册新用户,默认分配普通用户角色")
        public Result<String> register(@Valid @RequestBody RegisterDto registerDto) {
                // 检查用户名是否已存在
                SysUser existingUser = sysUserService.getByUsername(registerDto.getUsername());
                if (existingUser != null) {
                        return Result.error(400, "用户名已存在");
                }

                // 创建新用户
                SysUser newUser = new SysUser();
                newUser.setUsername(registerDto.getUsername());
                // 使用BCrypt加密密码
                newUser.setPassword(passwordEncoder.encode(registerDto.getPassword()));
                newUser.setRealName(registerDto.getRealName());
                newUser.setStatus(1); // 正常状态
                newUser.setDeleted(0); // 未删除

                // 保存用户
                boolean saved = sysUserService.save(newUser);
                if (!saved) {
                        return Result.error(500, "注册失败");
                }

                // 为新用户分配普通用户角色 (ROLE_USER, id=2)
                com.example.erplite.modules.system.entity.SysUserRole userRole = new com.example.erplite.modules.system.entity.SysUserRole();
                userRole.setUserId(newUser.getId());
                userRole.setRoleId(2L); // ROLE_USER
                sysUserRoleMapper.insert(userRole);

                return Result.success("注册成功");
        }

        @PostMapping("/reset-password")
        @Operation(summary = "重置密码", description = "通过用户名重置密码")
        public Result<String> resetPassword(@Valid @RequestBody ResetPasswordDto resetPasswordDto) {
                // 查找用户
                SysUser user = sysUserService.getByUsername(resetPasswordDto.getUsername());
                if (user == null) {
                        return Result.error(404, "用户不存在");
                }

                // 更新密码(使用BCrypt加密)
                user.setPassword(passwordEncoder.encode(resetPasswordDto.getNewPassword()));
                boolean updated = sysUserService.updateById(user);

                if (!updated) {
                        return Result.error(500, "密码重置失败");
                }

                return Result.success("密码重置成功");
        }

        @PostMapping("/logout")
        @Operation(summary = "用户登出", description = "登出当前用户")
        public Result<String> logout() {
                // Client side just drops the token
                return Result.success("Logout successful");
        }
}
