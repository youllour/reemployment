package com.employment.controller;

import com.employment.common.Result;
import com.employment.emptity.Bill;
import com.employment.service.impl.BillServiceImpl;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/bill")
public class BillController {

    @Autowired
    private BillServiceImpl billService;
    
    @GetMapping("/list")
    public Result<List<Bill>> list() {
        return Result.success(billService.findAll());
    }
    
    @GetMapping("/list-with-details")
    public Result<List<Bill>> listWithDetails() {
        return Result.success(billService.findAllWithDetails());
    }
    
    @GetMapping("/list-with-conditions")
    public Result<List<Bill>> listWithConditions(
            @RequestParam(required = false) String billType,
            @RequestParam(required = false) String billObject,
            @RequestParam(required = false) String objectName,
            @RequestParam(required = false) String paymentStatus) {
        List<Bill> bills = billService.findWithConditions(billType, billObject, objectName, paymentStatus);
        return Result.success(bills);
    }
    
    @GetMapping("/my")
    public Result<List<Bill>> myBills(HttpSession session) {
        String userType = (String) session.getAttribute("userType");
        Integer userId = (Integer) session.getAttribute("userId");
        
        if (userType == null || userId == null) {
            return Result.error("请先登录");
        }
        
        List<Bill> bills;
        if ("jobseeker".equals(userType)) {
            bills = billService.findByObjectId("求职者", userId.toString());
        } else if ("unitstaff".equals(userType)) {
            Integer unitId = (Integer) session.getAttribute("unitId");
            bills = billService.findByObjectId("用人单位", unitId.toString());
        } else {
            bills = billService.findAll();
        }
        
        return Result.success(bills);
    }
    
    @GetMapping("/{id}")
    public Result<Bill> getById(@PathVariable Integer id) {
        return Result.success(billService.findById(id));
    }
    
    @PostMapping("/pay/{id}")
    public Result<String> pay(@PathVariable Integer id) {
        Bill bill = billService.findById(id);
        if (bill == null) {
            return Result.error("账单不存在");
        }
        
        if ("已支付".equals(bill.getPaymentStatus())) {
            return Result.error("账单已支付");
        }
        
        bill.setPaymentStatus("已支付");
        bill.setPaymentDate(LocalDate.now());
        
        int result = billService.save(bill);
        if (result > 0) {
            return Result.success("缴费成功");
        }
        return Result.error("缴费失败");
    }
    
    @PostMapping("/save")
    public Result<String> save(@RequestBody Bill bill) {
        int result = billService.save(bill);
        if (result > 0) {
            return Result.success("保存成功");
        }
        return Result.error("保存失败");
    }
    
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        int result = billService.delete(id);
        if (result > 0) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}