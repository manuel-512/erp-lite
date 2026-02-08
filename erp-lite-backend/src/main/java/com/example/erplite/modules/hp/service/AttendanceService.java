package com.example.erplite.modules.hp.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.erplite.modules.hp.entity.AttendanceRecord;

public interface AttendanceService extends IService<AttendanceRecord> {
    void clockIn(Long userId);

    void clockOut(Long userId);
}
