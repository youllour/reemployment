package com.employment.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {
    
    @GetMapping("/")
    public String index() {
        return "redirect:/login";
    }
    
    @GetMapping("/login")
    public String login() {
        return "login";
    }
    
    @GetMapping("/register")
    public String register() {
        return "register";
    }
    
    @GetMapping("/admin/home")
    public String adminHome(HttpSession session, Model model) {
        if (!"admin".equals(session.getAttribute("userType"))) {
            return "redirect:/login";
        }
        model.addAttribute("username", session.getAttribute("username"));
        return "admin-home";
    }
    
    @GetMapping("/jobseeker/home")
    public String jobseekerHome(HttpSession session, Model model) {
        if (!"jobseeker".equals(session.getAttribute("userType"))) {
            return "redirect:/login";
        }
        model.addAttribute("user", session.getAttribute("user"));
        return "jobseeker-home";
    }
    
    @GetMapping("/unitstaff/home")
    public String unitstaffHome(HttpSession session, Model model) {
        if (!"unitstaff".equals(session.getAttribute("userType"))) {
            return "redirect:/login";
        }
        model.addAttribute("user", session.getAttribute("user"));
        return "unitstaff-home";
    }
}
