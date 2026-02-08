package com.example.erplite.modules.hp.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.erplite.common.result.Result;
import com.example.erplite.modules.hp.entity.AttendanceRecord;
import com.example.erplite.modules.hp.service.AttendanceService;
import com.example.erplite.modules.system.entity.SysUser;
import com.example.erplite.modules.system.service.SysUserService;
import com.example.erplite.security.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hr/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private SysUserService sysUserService;

    @Autowired
    private JwtUtils jwtUtils;

    // Helper to get current user ID
    private Long getCurrentUserId(String token) {
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        String username = jwtUtils.getUsernameFromToken(token);
        SysUser user = sysUserService.getByUsername(username);
        return user.getId();
    }

    @PostMapping("/clock")
    public Result<String> clock(@RequestHeader("Authorization") String token) {
        Long userId = getCurrentUserId(token);
        // Simple logic: if no clock-in today, clock in. else clock out.
        // In real app, might want explicit type (in/out) param
        // For simplicity, let's assume Clock In first call, Clock Out second call
        // But the service has clockIn/clockOut methods.

        // Let's modify to be explicit or auto-detect based on records
        attendanceService.clockIn(userId);
        return Result.success("Clocked In Successfully");
    }

    @PostMapping("/clock-out")
    public Result<String> clockOut(@RequestHeader("Authorization") String token) {
        Long userId = getCurrentUserId(token);
        attendanceService.clockOut(userId);
        return Result.success("Clocked Out Successfully");
    }

    @GetMapping("/my")
    public Result<List<AttendanceRecord>> getMyAttendance(@RequestHeader("Authorization") String token) {
        Long userId = getCurrentUserId(token);
        return Result.success(attendanceService.list(new LambdaQueryWrapper<AttendanceRecord>()
                .eq(AttendanceRecord::getUserId, userId)
                .orderByDesc(AttendanceRecord::getDate)));
    }
}
