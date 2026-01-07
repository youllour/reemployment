package com.employment.service.impl;

import com.employment.emptity.UnitStaff;
import com.employment.mapper.UnitStaffMapper;
import com.employment.service.UnitStaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UnitStaffServiceImpl implements UnitStaffService {
    
    @Autowired
    private UnitStaffMapper unitStaffMapper;
    
    @Override
    public List<UnitStaff> findAll() {
        return unitStaffMapper.findAll();
    }
    
    @Override
    public UnitStaff findById(Integer userId) {
        return unitStaffMapper.findById(userId);
    }
    
    @Override
    public UnitStaff login(String username, String userPassword) {
        System.out.println("UnitStaffServiceImpl.login 被调用: " + username + ", " + userPassword);
        UnitStaff staff = unitStaffMapper.login(username, userPassword);
        System.out.println("UnitStaffMapper 返回结果: " + staff);
        return staff;
    }
    
    @Override
    public int save(UnitStaff unitStaff) {
        if (unitStaff.getUserId() == null) {
            return unitStaffMapper.insert(unitStaff);
        } else {
            return unitStaffMapper.update(unitStaff);
        }
    }
    
    @Override
    public int delete(Integer userId) {
        return unitStaffMapper.delete(userId);
    }
}
