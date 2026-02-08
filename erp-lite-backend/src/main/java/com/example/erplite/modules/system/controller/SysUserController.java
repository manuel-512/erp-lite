package com.example.erplite.modules.system.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.erplite.common.exception.BusinessException;
import com.example.erplite.common.exception.SystemErrorCode;
import com.example.erplite.common.result.Result;
import com.example.erplite.modules.system.converter.SysUserConverter;
import com.example.erplite.modules.system.dto.SysUserDTO;
import com.example.erplite.modules.system.entity.SysUser;
import com.example.erplite.modules.system.service.SysUserService;
import com.example.erplite.modules.system.vo.SysUserVO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/system/users")
public class SysUserController {

    @Autowired
    private SysUserService sysUserService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private SysUserConverter sysUserConverter;

    @GetMapping
    public Result<IPage<SysUserVO>> list(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer limit,
            @RequestParam(required = false) String username) {
        Page<SysUser> pageParam = new Page<>(page, limit);
        QueryWrapper<SysUser> queryWrapper = new QueryWrapper<>();
        if (StringUtils.hasText(username)) {
            queryWrapper.like("username", username);
        }
        queryWrapper.orderByDesc("id");
        IPage<SysUser> pageResult = sysUserService.page(pageParam, queryWrapper);
        return Result.success(pageResult.convert(sysUserConverter::toVO));
    }

    @PostMapping
    public Result<Boolean> create(@RequestBody @Valid SysUserDTO userDTO) {
        SysUser user = sysUserConverter.toEntity(userDTO);
        // Init default password if not provided
        if (!StringUtils.hasText(user.getPassword())) {
            user.setPassword(passwordEncoder.encode("123456"));
        } else {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        return Result.success(sysUserService.save(user));
    }

    @PutMapping("/{id}")
    public Result<Boolean> update(@PathVariable Long id, @RequestBody @Valid SysUserDTO userDTO) {
        SysUser user = sysUserService.getById(id);
        if (user == null) {
            throw new BusinessException(SystemErrorCode.USER_NOT_FOUND);
        }
        sysUserConverter.updateEntity(userDTO, user);
        // Handle password update if provided
        if (StringUtils.hasText(userDTO.getPassword())) {
            user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        }
        return Result.success(sysUserService.updateById(user));
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        return Result.success(sysUserService.removeById(id));
    }
}
