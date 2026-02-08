package com.example.erplite.modules.system.controller;

import com.example.erplite.common.result.Result;
import com.example.erplite.modules.system.dto.JwtResponse;
import com.example.erplite.modules.system.dto.LoginDto;
import com.example.erplite.security.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

        @Autowired
        private AuthenticationManager authenticationManager;

        @Autowired
        private JwtUtils jwtUtils;

        @Autowired
        private com.example.erplite.modules.system.service.SysUserService sysUserService;

        @PostMapping("/login")
        public Result<JwtResponse> login(@RequestBody LoginDto loginDto) {
                Authentication authentication = authenticationManager.authenticate(
                                new UsernamePasswordAuthenticationToken(loginDto.getUsername(),
                                                loginDto.getPassword()));

                SecurityContextHolder.getContext().setAuthentication(authentication);
                String jwt = jwtUtils.generateToken(loginDto.getUsername());

                // Get User Detail
                com.example.erplite.modules.system.entity.SysUser user = sysUserService
                                .getByUsername(loginDto.getUsername());

                if (user == null) {
                        return Result.error(401, "User details not found");
                }

                // TODO: Get actual role from Principal
                String role = "ROLE_USER";

                return Result.success(new JwtResponse(jwt, loginDto.getUsername(), user.getId(), role));
        }

        @PostMapping("/logout")
        public Result<String> logout() {
                // Client side just drops the token
                return Result.success("Logout successful");
        }
}
