package com.employment.service;

import com.employment.emptity.Resume;
import com.employment.mapper.ResumeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;


public interface ResumeService {
    public List<Resume> findAll();
    
    public Resume findById(Integer resumeId);
    
    public Resume findByJobSeekerId(Integer jobSeekerId);
    
    public List<Resume> findByConditions(Map<String, Object> params);
    
    public int save(Resume resume);
    
    public int delete(Integer resumeId);
}