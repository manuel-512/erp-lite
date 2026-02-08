package com.example.erplite.modules.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.erplite.modules.system.entity.SysOperLog;
import com.example.erplite.modules.system.mapper.SysOperLogMapper;
import com.example.erplite.modules.system.service.SysOperLogService;
import org.springframework.stereotype.Service;

@Service
public class SysOperLogServiceImpl extends ServiceImpl<SysOperLogMapper, SysOperLog> implements SysOperLogService {
}
