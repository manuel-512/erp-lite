package com.example.erplite.modules.hp.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.erplite.common.result.Result;
import com.example.erplite.modules.hp.entity.LeaveApplication;
import com.example.erplite.modules.hp.service.LeaveService;
import com.example.erplite.modules.system.entity.SysUser;
import com.example.erplite.modules.system.service.SysUserService;
import com.example.erplite.security.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/hr/leaves")
public class LeaveController {

    @Autowired
    private LeaveService leaveService;

    @Autowired
    private SysUserService sysUserService;

    @Autowired
    private JwtUtils jwtUtils;

    private Long getCurrentUserId(String token) {
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        String username = jwtUtils.getUsernameFromToken(token);
        SysUser user = sysUserService.getByUsername(username);
        return user.getId();
    }

    @PostMapping
    public Result<String> applyLeave(@RequestHeader("Authorization") String token,
            @RequestBody LeaveApplication leave) {
        Long userId = getCurrentUserId(token);
        leave.setUserId(userId);
        leave.setStatus(0); // Pending
        leaveService.save(leave);
        return Result.success("Application Submitted");
    }

    @GetMapping("/my")
    public Result<List<LeaveApplication>> getMyLeaves(@RequestHeader("Authorization") String token) {
        Long userId = getCurrentUserId(token);
        return Result.success(leaveService.list(new LambdaQueryWrapper<LeaveApplication>()
                .eq(LeaveApplication::getUserId, userId)
                .orderByDesc(LeaveApplication::getCreateTime)));
    }

    // For Approvers
    @GetMapping("/approvals")
    public Result<List<LeaveApplication>> getApprovals() {
        // In real app, check permission
        return Result.success(leaveService.list(new LambdaQueryWrapper<LeaveApplication>()
                .eq(LeaveApplication::getStatus, 0)
                .orderByDesc(LeaveApplication::getCreateTime)));
    }

    @PutMapping("/{id}/audit")
    public Result<String> auditLeave(@PathVariable Long id, @RequestBody LeaveApplication audit) {
        LeaveApplication leave = leaveService.getById(id);
        if (leave == null)
            return Result.error("Leave not found");

        leave.setStatus(audit.getStatus()); // 1: Approve, 2: Reject
        leave.setApproverId(audit.getApproverId()); // Should get from current user
        leaveService.updateById(leave);
        return Result.success("Audited");
    }
}
