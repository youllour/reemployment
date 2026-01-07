package com.employment.service.impl;

import com.employment.emptity.HireRecord;
import com.employment.emptity.JobSeeker;
import com.employment.emptity.Position;
import com.employment.mapper.HireRecordMapper;
import com.employment.mapper.JobSeekerMapper;
import com.employment.mapper.PositionMapper;
import com.employment.service.HireRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class HireRecordServiceImpl implements HireRecordService {
    
    @Autowired
    private HireRecordMapper hireRecordMapper;
    
    @Autowired
    private JobSeekerMapper jobSeekerMapper;
    
    @Autowired
    private PositionMapper positionMapper;
    
    public List<HireRecord> findAll() {
        return hireRecordMapper.findAll();
    }
    
    public HireRecord findById(Integer hireId) {
        return hireRecordMapper.findById(hireId);
    }
    
    public int save(HireRecord hireRecord) {
        return hireRecordMapper.insert(hireRecord);
    }
    
    public int delete(Integer hireId) {
        return hireRecordMapper.delete(hireId);
    }
    
    public List<HireRecord> findByConditions(Integer jobSeekerId, Integer positionId, String hireDate) {
        return hireRecordMapper.findByConditions(jobSeekerId, positionId, hireDate);
    }
    
    public HireRecord findByJobSeekerAndPosition(Integer jobSeekerId, Integer positionId) {
        return hireRecordMapper.findByJobSeekerAndPosition(jobSeekerId, positionId);
    }
    
    public List<HireRecord> findWithDisplayInfo(Integer jobSeekerId, Integer positionId, String hireDate) {
        List<HireRecord> hireRecords = hireRecordMapper.findByConditions(jobSeekerId, positionId, hireDate);
        
        for (HireRecord hireRecord : hireRecords) {
            // 获取求职者昵称
            if (hireRecord.getJobSeekerId() != null) {
                JobSeeker jobSeeker = jobSeekerMapper.findById(hireRecord.getJobSeekerId());
                if (jobSeeker != null) {
                    hireRecord.setJobSeekerName(jobSeeker.getUserName());
                }
            }
            
            // 获取职位名称
            if (hireRecord.getPositionId() != null) {
                Position position = positionMapper.findById(hireRecord.getPositionId());
                if (position != null) {
                    hireRecord.setPositionName(position.getPositionName());
                }
            }
        }
        
        return hireRecords;
    }
}