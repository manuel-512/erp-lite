package com.example.erplite.modules.crm.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.erplite.modules.crm.entity.Customer;
import com.example.erplite.modules.crm.mapper.CustomerMapper;
import com.example.erplite.modules.crm.service.CustomerService;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl extends ServiceImpl<CustomerMapper, Customer> implements CustomerService {
}
