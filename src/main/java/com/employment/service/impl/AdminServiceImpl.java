package com.employment.service.impl;

import com.employment.emptity.Admin;
import com.employment.mapper.AdminMapper;
import com.employment.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements AdminService {
    
    @Autowired
    private AdminMapper adminMapper;
    
    @Override
    public Admin login(String adminName, String adminPassword) {
        System.out.println("AdminServiceImpl.login 被调用: " + adminName + ", " + adminPassword);
        Admin admin = adminMapper.login(adminName, adminPassword);
        System.out.println("AdminMapper 返回结果: " + admin);
        return admin;
    }
    
    @Override
    public Admin findById(Integer adminId) {
        return adminMapper.findById(adminId);
    }
}
