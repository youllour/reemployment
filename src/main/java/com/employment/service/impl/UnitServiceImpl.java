package com.employment.service.impl;

import com.employment.emptity.Unit;
import com.employment.mapper.UnitMapper;
import com.employment.service.UnitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UnitServiceImpl implements UnitService {
    
    @Autowired
    private UnitMapper unitMapper;
    
    public List<Unit> findAll() {
        return unitMapper.findAll();
    }
    
    public Unit findById(Integer unitId) {
        return unitMapper.findById(unitId);
    }
    
    public int save(Unit unit) {
        if (unit.getUnitId() == null) {
            return unitMapper.insert(unit);
        } else {
            return unitMapper.update(unit);
        }
    }
    
    public int delete(Integer unitId) {
        return unitMapper.delete(unitId);
    }
}
