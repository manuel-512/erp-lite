package com.example.erplite.modules.finance.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.erplite.modules.finance.entity.Reimbursement;
import com.example.erplite.modules.finance.entity.ReimbursementItem;
import com.example.erplite.modules.finance.mapper.ReimbursementMapper;
import com.example.erplite.modules.finance.service.ReimbursementItemService;
import com.example.erplite.modules.finance.service.ReimbursementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ReimbursementServiceImpl extends ServiceImpl<ReimbursementMapper, Reimbursement>
        implements ReimbursementService {

    @Autowired
    private ReimbursementItemService reimbursementItemService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void submitReimbursement(Reimbursement reimbursement) {
        // 1. Calculate total amount if not provided
        List<ReimbursementItem> items = reimbursement.getItems();
        if (items != null && !items.isEmpty()) {
            BigDecimal total = BigDecimal.ZERO;
            for (ReimbursementItem item : items) {
                if (item.getAmount() != null) {
                    total = total.add(item.getAmount());
                }
            }
            reimbursement.setTotalAmount(total);
        }

        // 2. Save main order
        reimbursement.setStatus(0); // Pending
        save(reimbursement);

        // 3. Save items
        if (items != null) {
            for (ReimbursementItem item : items) {
                item.setReimbursementId(reimbursement.getId());
            }
            reimbursementItemService.saveBatch(items);
        }
    }
}
