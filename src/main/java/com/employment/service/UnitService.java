package com.employment.service;

import com.employment.emptity.Unit;
import com.employment.mapper.UnitMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


public interface UnitService {

    
    public List<Unit> findAll();
    
    public Unit findById(Integer unitId);
    
    public int save(Unit unit);
    
    public int delete(Integer unitId);
}
