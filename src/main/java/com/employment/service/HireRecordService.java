package com.employment.service;

import com.employment.emptity.HireRecord;

import java.util.List;

public interface HireRecordService {

    public List<HireRecord> findAll();
    
    public HireRecord findById(Integer hireId);
    
    public int save(HireRecord hireRecord);
    
    public int delete(Integer hireId);
    
    public List<HireRecord> findByConditions(Integer jobSeekerId, Integer positionId, String hireDate);
    
    public HireRecord findByJobSeekerAndPosition(Integer jobSeekerId, Integer positionId);
    
    public List<HireRecord> findWithDisplayInfo(Integer jobSeekerId, Integer positionId, String hireDate);
}