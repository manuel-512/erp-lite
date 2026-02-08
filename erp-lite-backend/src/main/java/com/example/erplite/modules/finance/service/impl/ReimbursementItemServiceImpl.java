package com.example.erplite.modules.finance.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.erplite.modules.finance.entity.ReimbursementItem;
import com.example.erplite.modules.finance.mapper.ReimbursementItemMapper;
import com.example.erplite.modules.finance.service.ReimbursementItemService;
import org.springframework.stereotype.Service;

@Service
public class ReimbursementItemServiceImpl extends ServiceImpl<ReimbursementItemMapper, ReimbursementItem>
        implements ReimbursementItemService {
}
