package com.example.erplite.modules.hp.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.erplite.modules.hp.entity.LeaveApplication;
import com.example.erplite.modules.hp.mapper.LeaveApplicationMapper;
import com.example.erplite.modules.hp.service.LeaveService;
import org.springframework.stereotype.Service;

@Service
public class LeaveServiceImpl extends ServiceImpl<LeaveApplicationMapper, LeaveApplication> implements LeaveService {
}
