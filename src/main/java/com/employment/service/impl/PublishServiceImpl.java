package com.employment.service.impl;

import com.employment.emptity.Publish;
import com.employment.emptity.UnitStaff;
import com.employment.emptity.Position;
import com.employment.mapper.PublishMapper;
import com.employment.mapper.UnitStaffMapper;
import com.employment.mapper.PositionMapper;
import com.employment.service.PublishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PublishServiceImpl implements PublishService {

    @Autowired
    private PublishMapper publishMapper;

    @Autowired
    private UnitStaffMapper unitStaffMapper;

    @Autowired
    private PositionMapper positionMapper;

    public List<Publish> findAll() {
        return publishMapper.findAll();
    }

    public List<Publish> findByConditions(Integer userId, Integer positionId) {
        return publishMapper.findByConditions(userId, positionId);
    }

    public int save(Publish publish) {
        return publishMapper.insert(publish);
    }

    public int delete(Integer userId, Integer positionId) {
        return publishMapper.delete(userId, positionId);
    }
}