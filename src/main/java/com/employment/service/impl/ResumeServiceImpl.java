package com.employment.service.impl;

import com.employment.emptity.Resume;
import com.employment.mapper.ResumeMapper;
import com.employment.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ResumeServiceImpl implements ResumeService {
    
    @Autowired
    private ResumeMapper resumeMapper;
    
    public List<Resume> findAll() {
        return resumeMapper.findAll();
    }
    
    public Resume findById(Integer resumeId) {
        return resumeMapper.findById(resumeId);
    }
    
    public Resume findByJobSeekerId(Integer jobSeekerId) {
        return resumeMapper.findByJobSeekerId(jobSeekerId);
    }
    
    public List<Resume> findByConditions(Map<String, Object> params) {
        return resumeMapper.findByConditions(params);
    }
    
    public int save(Resume resume) {
        if (resume.getResumeId() == null) {
            return resumeMapper.insert(resume);
        } else {
            return resumeMapper.update(resume);
        }
    }
    
    public int delete(Integer resumeId) {
        return resumeMapper.delete(resumeId);
    }
}