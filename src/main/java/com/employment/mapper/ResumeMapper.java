package com.employment.mapper;

import com.employment.emptity.Resume;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface ResumeMapper {
    
    List<Resume> findAll();
    
    Resume findById(Integer resumeId);
    
    Resume findByJobSeekerId(Integer jobSeekerId);
    
    List<Resume> findByConditions(Map<String, Object> params);
    
    int insert(Resume resume);
    
    int update(Resume resume);
    
    int delete(Integer resumeId);
}