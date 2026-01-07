package com.employment.service;

import com.employment.emptity.JobSeeker;
import com.employment.mapper.JobSeekerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


public interface JobSeekerService {

    public List<JobSeeker> findAll() ;
    
    public JobSeeker findById(Integer userId);
    
    public JobSeeker login(String userName, String userPassword);
    
    public int save(JobSeeker jobSeeker);
    
    public int delete(Integer userId);
    
    public boolean register(JobSeeker jobSeeker);
}
