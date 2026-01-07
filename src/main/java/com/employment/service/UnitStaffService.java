package com.employment.service;

import com.employment.emptity.UnitStaff;
import java.util.List;

public interface UnitStaffService {

    public List<UnitStaff> findAll();

    public UnitStaff findById(Integer userId);

    public UnitStaff login(String username, String userPassword);

    public int save(UnitStaff unitStaff);

    public int delete(Integer userId);
}
