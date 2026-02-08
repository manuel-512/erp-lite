package com.example.erplite.modules.finance.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.erplite.common.result.Result;
import com.example.erplite.modules.finance.entity.Reimbursement;
import com.example.erplite.modules.finance.entity.ReimbursementItem;
import com.example.erplite.modules.finance.service.ReimbursementItemService;
import com.example.erplite.modules.finance.service.ReimbursementService;
import com.example.erplite.modules.system.entity.SysUser;
import com.example.erplite.modules.system.service.SysUserService;
import com.example.erplite.security.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/finance/reimbursements")
public class ReimbursementController {

    @Autowired
    private ReimbursementService reimbursementService;

    @Autowired
    private ReimbursementItemService reimbursementItemService;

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
    public Result<String> submit(@RequestHeader("Authorization") String token,
            @RequestBody Reimbursement reimbursement) {
        Long userId = getCurrentUserId(token);
        reimbursement.setUserId(userId);
        reimbursementService.submitReimbursement(reimbursement);
        return Result.success("Reimbursement Submitted");
    }

    @GetMapping
    public Result<List<Reimbursement>> getMyReimbursements(@RequestHeader("Authorization") String token) {
        Long userId = getCurrentUserId(token);
        List<Reimbursement> list = reimbursementService.list(new LambdaQueryWrapper<Reimbursement>()
                .eq(Reimbursement::getUserId, userId)
                .orderByDesc(Reimbursement::getCreateTime));
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<Reimbursement> getDetail(@PathVariable Long id) {
        Reimbursement reimbursement = reimbursementService.getById(id);
        if (reimbursement != null) {
            List<ReimbursementItem> items = reimbursementItemService.list(new LambdaQueryWrapper<ReimbursementItem>()
                    .eq(ReimbursementItem::getReimbursementId, id));
            reimbursement.setItems(items);
        }
        return Result.success(reimbursement);
    }

    // For Finance Audit
    @GetMapping("/audit")
    public Result<List<Reimbursement>> getAuditList() {
        return Result.success(reimbursementService.list(new LambdaQueryWrapper<Reimbursement>()
                .eq(Reimbursement::getStatus, 0) // Pending
                .orderByAsc(Reimbursement::getCreateTime)));
    }

    @PutMapping("/{id}/status")
    public Result<String> updateStatus(@PathVariable Long id, @RequestBody Reimbursement body) {
        Reimbursement reimbursement = reimbursementService.getById(id);
        if (reimbursement == null)
            return Result.error("Not Found");

        reimbursement.setStatus(body.getStatus());
        reimbursement.setRemark(body.getRemark());
        reimbursementService.updateById(reimbursement);
        return Result.success("Status Updated");
    }
}
