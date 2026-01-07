package com.employment.mapper;

import com.employment.emptity.JobSeeker;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface JobSeekerMapper {
    
    @Select("SELECT * FROM job_seeker")
    List<JobSeeker> findAll();
    
    @Select("SELECT * FROM job_seeker WHERE user_id = #{userId}")
    JobSeeker findById(Integer userId);
    
    @Select("SELECT * FROM job_seeker WHERE user_name = #{userName} AND user_password = #{userPassword}")
    JobSeeker login(@Param("userName") String userName, @Param("userPassword") String userPassword);
    
    @Select("SELECT * FROM job_seeker WHERE user_name = #{userName}")
    JobSeeker findByUserName(String userName);
    
    int insert(JobSeeker jobSeeker);
    
    int update(JobSeeker jobSeeker);
    
    @Delete("DELETE FROM job_seeker WHERE user_id = #{userId}")
    int delete(Integer userId);
    
    List<JobSeeker> findByConditions(@Param("userName") String userName, 
                                   @Param("gender") String gender, 
                                   @Param("age") Integer age, 
                                   @Param("jobStatus") String jobStatus);
}
