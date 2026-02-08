package com.example.erplite.modules.hp.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.erplite.modules.hp.entity.AttendanceRecord;
import com.example.erplite.modules.hp.mapper.AttendanceRecordMapper;
import com.example.erplite.modules.hp.service.AttendanceService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class AttendanceServiceImpl extends ServiceImpl<AttendanceRecordMapper, AttendanceRecord>
        implements AttendanceService {

    @Override
    public void clockIn(Long userId) {
        LocalDate today = LocalDate.now();
        AttendanceRecord record = getOne(new LambdaQueryWrapper<AttendanceRecord>()
                .eq(AttendanceRecord::getUserId, userId)
                .eq(AttendanceRecord::getDate, today));

        if (record == null) {
            record = new AttendanceRecord();
            record.setUserId(userId);
            record.setDate(today);
            record.setClockInTime(LocalDateTime.now());
            // Logically determine status here (e.g., if now > 9:00, status = late)
            int hour = LocalDateTime.now().getHour();
            if (hour >= 9) {
                record.setStatus(1); // Late
            } else {
                record.setStatus(0); // Normal
            }
            save(record);
        }
    }

    @Override
    public void clockOut(Long userId) {
        LocalDate today = LocalDate.now();
        AttendanceRecord record = getOne(new LambdaQueryWrapper<AttendanceRecord>()
                .eq(AttendanceRecord::getUserId, userId)
                .eq(AttendanceRecord::getDate, today));

        if (record != null) {
            record.setClockOutTime(LocalDateTime.now());
            // Logically determine status again if needed
            updateById(record);
        }
    }
}
