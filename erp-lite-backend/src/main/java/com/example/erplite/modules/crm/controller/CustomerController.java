package com.example.erplite.modules.crm.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.erplite.common.result.Result;
import com.example.erplite.modules.crm.entity.Customer;
import com.example.erplite.modules.crm.entity.FollowUp;
import com.example.erplite.modules.crm.service.CustomerService;
import com.example.erplite.modules.crm.service.FollowUpService;
import com.example.erplite.modules.system.entity.SysUser;
import com.example.erplite.modules.system.service.SysUserService;
import com.example.erplite.security.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/crm")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private FollowUpService followUpService;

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

    @GetMapping("/customers")
    public Result<List<Customer>> list(@RequestHeader("Authorization") String token,
            @RequestParam(required = false) Boolean publicSea) {
        Long userId = getCurrentUserId(token);
        LambdaQueryWrapper<Customer> query = new LambdaQueryWrapper<>();

        if (Boolean.TRUE.equals(publicSea)) {
            query.isNull(Customer::getOwnerId);
        } else {
            // My customers or all if admin? Let's assume My Customers for now
            query.eq(Customer::getOwnerId, userId);
        }

        return Result.success(customerService.list(query));
    }

    @PostMapping("/customers")
    public Result<String> addCustomer(@RequestHeader("Authorization") String token, @RequestBody Customer customer) {
        Long userId = getCurrentUserId(token);
        customer.setOwnerId(userId); // Default to creator
        customerService.save(customer);
        return Result.success("Customer Created");
    }

    @PostMapping("/customers/{id}/assign")
    public Result<String> assignCustomer(@RequestHeader("Authorization") String token,
            @PathVariable Long id,
            @RequestBody Customer request) {
        Customer customer = customerService.getById(id);
        if (customer == null)
            return Result.error("Not Found");

        // request.getOwnerId() could be null (to Public Sea) or a specific ID
        customer.setOwnerId(request.getOwnerId());
        customerService.updateById(customer);
        return Result.success("Assigned");
    }

    @PostMapping("/followups")
    public Result<String> addFollowUp(@RequestHeader("Authorization") String token, @RequestBody FollowUp followUp) {
        Long userId = getCurrentUserId(token);
        followUp.setUserId(userId);
        if (followUp.getContactTime() == null) {
            followUp.setContactTime(java.time.LocalDateTime.now());
        }
        followUpService.save(followUp);
        return Result.success("Follow-up Added");
    }

    @GetMapping("/customers/{id}/followups")
    public Result<List<FollowUp>> getFollowUps(@PathVariable Long id) {
        return Result.success(followUpService.list(new LambdaQueryWrapper<FollowUp>()
                .eq(FollowUp::getCustomerId, id)
                .orderByDesc(FollowUp::getContactTime)));
    }
}
