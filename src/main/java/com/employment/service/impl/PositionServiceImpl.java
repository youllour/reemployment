package com.employment.service.impl;

import com.employment.emptity.Position;
import com.employment.mapper.PositionMapper;
import com.employment.service.PositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PositionServiceImpl implements PositionService {
    
    @Autowired
    private PositionMapper positionMapper;
    
    public List<Position> findAll() {
        return positionMapper.findAll();
    }
    
    public Position findById(Integer positionId) {
        return positionMapper.findById(positionId);
    }
    
    public int save(Position position) {
        // 如果传入了 unit 对象，提取 unitId
        if (position.getUnit() != null && position.getUnit().getUnitId() != null) {
            position.setUnitId(position.getUnit().getUnitId());
        }
        
        if (position.getPositionId() == null) {
            return positionMapper.insert(position);
        } else {
            return positionMapper.update(position);
        }
    }
    
    public int delete(Integer positionId) {
        return positionMapper.delete(positionId);
    }
    
    public List<Position> findByConditions(String positionName, String positionType, String status) {
        return positionMapper.findByConditions(positionName, positionType, status);
    }
}
