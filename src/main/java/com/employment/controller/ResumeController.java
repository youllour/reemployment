package com.employment.controller;

import com.employment.common.Result;
import com.employment.emptity.Resume;
import com.employment.service.impl.ResumeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/resume")
public class ResumeController {
    
    @Autowired
    private ResumeServiceImpl resumeService;
    
    @GetMapping("/list")
    public Result<List<Resume>> list(@RequestParam(required = false) String jobSeekerName,
                                     @RequestParam(required = false) String RealName,
                                     @RequestParam(required = false) String PhoneNumber,
                                     @RequestParam(required = false) String educationLevel,
                                     @RequestParam(required = false) String schoolName) {
        if (jobSeekerName != null || RealName != null || PhoneNumber != null || educationLevel != null || schoolName != null) {
            // 构建查询条件
            java.util.HashMap<String, Object> params = new java.util.HashMap<>();
            params.put("jobSeekerName", jobSeekerName);
            params.put("RealName", RealName);
            params.put("PhoneNumber", PhoneNumber);
            params.put("educationLevel", educationLevel);
            params.put("schoolName", schoolName);
            
            List<Resume> resumes = resumeService.findByConditions(params);
            return Result.success(resumes);
        } else {
            return Result.success(resumeService.findAll());
        }
    }
    
    @GetMapping("/{id}")
    public Result<Resume> getById(@PathVariable Integer id) {
        return Result.success(resumeService.findById(id));
    }
    
    @GetMapping("/jobseeker/{jobSeekerId}")
    public Result<Resume> getByJobSeekerId(@PathVariable Integer jobSeekerId) {
        return Result.success(resumeService.findByJobSeekerId(jobSeekerId));
    }
    
    @PostMapping("/save")
    public Result<String> save(@RequestBody Resume resume) {
        int result = resumeService.save(resume);
        if (result > 0) {
            return Result.success("保存成功");
        }
        return Result.error("保存失败");
    }
    
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        int result = resumeService.delete(id);
        if (result > 0) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}