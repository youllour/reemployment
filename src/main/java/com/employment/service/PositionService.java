package com.employment.service;

import com.employment.emptity.Position;
import com.employment.mapper.PositionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


public interface PositionService {
    public List<Position> findAll();
    
    public Position findById(Integer positionId);
    
    public int save(Position position);
    
    public int delete(Integer positionId);
}
