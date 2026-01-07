package com.employment.service.impl;

import com.employment.emptity.JobSeeker;
import com.employment.mapper.JobSeekerMapper;
import com.employment.service.JobSeekerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobSeekerServiceImpl implements JobSeekerService {
    
    @Autowired
    private JobSeekerMapper jobSeekerMapper;
    
    public List<JobSeeker> findAll() {
        return jobSeekerMapper.findAll();
    }
    
    public JobSeeker findById(Integer userId) {
        return jobSeekerMapper.findById(userId);
    }
    
    public JobSeeker login(String userName, String userPassword) {
        return jobSeekerMapper.login(userName, userPassword);
    }
    
    public int save(JobSeeker jobSeeker) {
        if (jobSeeker.getUserId() == null) {
            return jobSeekerMapper.insert(jobSeeker);
        } else {
            return jobSeekerMapper.update(jobSeeker);
        }
    }
    
    public int delete(Integer userId) {
        return jobSeekerMapper.delete(userId);
    }
    
    public boolean register(JobSeeker jobSeeker) {
        // 检查用户名是否已存在
        JobSeeker existingUser = jobSeekerMapper.findByUserName(jobSeeker.getUserName());
        if (existingUser != null) {
            return false; // 用户名已存在
        }
        // 插入新用户
        int result = jobSeekerMapper.insert(jobSeeker);
        return result > 0;
    }
    
    public List<JobSeeker> findByConditions(String userName, String gender, Integer age, String jobStatus) {
        return jobSeekerMapper.findByConditions(userName, gender, age, jobStatus);
    }
}
