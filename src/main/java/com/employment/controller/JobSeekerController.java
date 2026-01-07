package com.employment.controller;

import com.employment.common.Result;
import com.employment.emptity.JobSeeker;
import com.employment.service.impl.JobSeekerServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobseeker")
public class JobSeekerController {
    
    @Autowired
    private JobSeekerServiceImpl jobSeekerService;
    
    @GetMapping("/list")
    public Result<List<JobSeeker>> list(String userName, String gender, Integer age, String jobStatus) {
        List<JobSeeker> jobSeekers = jobSeekerService.findByConditions(userName, gender, age, jobStatus);
        return Result.success(jobSeekers);
    }
    
    @GetMapping("/{id}")
    public Result<JobSeeker> getById(@PathVariable Integer id) {
        return Result.success(jobSeekerService.findById(id));
    }
    
    @PostMapping("/login")
    public Result<JobSeeker> login(@RequestBody JobSeeker jobSeeker) {
        JobSeeker user = jobSeekerService.login(jobSeeker.getUserName(), jobSeeker.getUserPassword());
        if (user != null) {
            return Result.success("登录成功", user);
        }
        return Result.error("用户名或密码错误");
    }
    
    @PostMapping("/save")
    public Result<String> save(@RequestBody JobSeeker jobSeeker) {
        int result = jobSeekerService.save(jobSeeker);
        if (result > 0) {
            return Result.success("保存成功");
        }
        return Result.error("保存失败");
    }
    
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        int result = jobSeekerService.delete(id);
        if (result > 0) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}
