package com.example.erplite.modules.finance.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.erplite.modules.finance.entity.Reimbursement;

public interface ReimbursementService extends IService<Reimbursement> {
    void submitReimbursement(Reimbursement reimbursement);
}
