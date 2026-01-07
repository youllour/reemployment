package com.employment.controller;

import ch.qos.logback.classic.Logger;
import com.employment.common.Result;
import com.employment.emptity.Admin;
import com.employment.emptity.JobSeeker;
import com.employment.emptity.UnitStaff;
import com.employment.service.impl.AdminServiceImpl;
import com.employment.service.impl.JobSeekerServiceImpl;
import com.employment.service.impl.UnitStaffServiceImpl;
import jakarta.servlet.http.HttpSession;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class LoginController {

    @Autowired
    private AdminServiceImpl adminService;
    
    @Autowired
    private JobSeekerServiceImpl jobSeekerService;
    
    @Autowired
    private UnitStaffServiceImpl unitStaffService;
    
    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody Map<String, String> loginData, HttpSession session) {
        String username = loginData.get("username");
        String password = loginData.get("password");
        String userType = loginData.get("userType");
        
        System.out.println("收到登录请求: userType=" + userType + ", username=" + username+", password=" + password);
        
        Map<String, Object> data = new HashMap<>();
        
        if ("admin".equals(userType)) {
            Admin admin = adminService.login(username, password);

            System.out.println("管理员登录结果: " + (admin != null ? "成功" : "失败"));
            if (admin != null) {
                session.setAttribute("userType", "admin");
                session.setAttribute("userId", admin.getAdminId());
                session.setAttribute("username", admin.getAdminName());
                session.setAttribute("user", admin);
                
                data.put("userType", "admin");
                data.put("user", admin);
                
                System.out.println("Session设置成功, sessionId: " + session.getId());
                return Result.success("登录成功", data);
            }
        } else if ("jobseeker".equals(userType)) {
            JobSeeker jobSeeker = jobSeekerService.login(username, password);
            System.out.println("求职者登录结果: " + (jobSeeker != null ? "成功" : "失败"));
            if (jobSeeker != null) {
                session.setAttribute("userType", "jobseeker");
                session.setAttribute("userId", jobSeeker.getUserId());
                session.setAttribute("username", jobSeeker.getUserName());
                session.setAttribute("user", jobSeeker);
                
                data.put("userType", "jobseeker");
                data.put("user", jobSeeker);
                
                System.out.println("Session设置成功, sessionId: " + session.getId());
                return Result.success("登录成功", data);
            }
        } else if ("unitstaff".equals(userType)) {
            UnitStaff unitStaff = unitStaffService.login(username, password);
            System.out.println("单位员工登录结果: " + (unitStaff != null ? "成功" : "失败"));
            if (unitStaff != null) {
                session.setAttribute("userType", "unitstaff");
                session.setAttribute("userId", unitStaff.getUserId());
                session.setAttribute("username", unitStaff.getUsername());
                session.setAttribute("user", unitStaff);
                session.setAttribute("unitId", unitStaff.getUnitId());
                
                data.put("userType", "unitstaff");
                data.put("user", unitStaff);
                
                System.out.println("Session设置成功, sessionId: " + session.getId());
                return Result.success("登录成功", data);
            }
        }
        
        System.out.println("登录失败: 用户名或密码错误");
        return Result.error("用户名或密码错误");
    }
    
    @PostMapping("/logout")
    public Result<String> logout(HttpSession session) {
        session.invalidate();
        return Result.success("退出成功");
    }
    
    @GetMapping("/current")
    public Result<Map<String, Object>> getCurrentUser(HttpSession session) {
        String userType = (String) session.getAttribute("userType");
        if (userType == null) {
            return Result.error("未登录");
        }
        
        Map<String, Object> data = new HashMap<>();
        data.put("userType", userType);
        data.put("userId", session.getAttribute("userId"));
        data.put("username", session.getAttribute("username"));
        data.put("user", session.getAttribute("user"));
        
        return Result.success(data);
    }
    
    @PostMapping("/register/jobseeker")
    public Result<String> registerJobSeeker(@RequestBody JobSeeker jobSeeker) {
        // 设置默认值
        if (jobSeeker.getGender() == null || jobSeeker.getGender().isEmpty()) {
            jobSeeker.setGender(null);
        }
        if (jobSeeker.getAge() == null || jobSeeker.getAge().isEmpty()) {
            jobSeeker.setAge(null);
        }
        if (jobSeeker.getAddress() == null || jobSeeker.getAddress().isEmpty()) {
            jobSeeker.setAddress(null);
        }
        // 设置默认的求职状态
        if (jobSeeker.getJobStatus() == null || jobSeeker.getJobStatus().isEmpty()) {
            jobSeeker.setJobStatus("求职中");
        }
        
        boolean success = jobSeekerService.register(jobSeeker);
        if (success) {
            return Result.success("注册成功");
        } else {
            return Result.error("用户名已存在");
        }
    }
}
