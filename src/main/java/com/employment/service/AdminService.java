package com.employment.service;

import com.employment.emptity.Admin;

public interface AdminService {
    public Admin login(String adminName, String adminPassword);
    public Admin findById(Integer adminId);
}
