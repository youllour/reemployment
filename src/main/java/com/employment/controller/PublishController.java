package com.employment.controller;

import com.employment.common.Result;
import com.employment.emptity.Publish;
import com.employment.emptity.UnitStaff;
import com.employment.emptity.Position;
import com.employment.service.impl.PublishServiceImpl;
import com.employment.service.impl.UnitStaffServiceImpl;
import com.employment.service.impl.PositionServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/publish")
public class PublishController {

    @Autowired
    private PublishServiceImpl publishService;

    @Autowired
    private UnitStaffServiceImpl unitStaffService;

    @Autowired
    private PositionServiceImpl positionService;

    @GetMapping("/list")
    public Result<List<Publish>> list(Integer userId, Integer positionId) {
        List<Publish> publishRecords;
        if (userId != null || positionId != null) {
            publishRecords = publishService.findByConditions(userId, positionId);
        } else {
            publishRecords = publishService.findAll();
        }
        
        // 为每条发布记录添加员工用户名和职位名称
        return getListResult(publishRecords);
    }

    private Result<List<Publish>> getListResult(List<Publish> publishRecords) {
        for (Publish publish : publishRecords) {
            // 获取员工用户名
            UnitStaff unitStaff = unitStaffService.findById(publish.getUserId());
            if (unitStaff != null) {
                publish.setUserName(unitStaff.getUsername());
            }

            // 获取职位名称
            Position position = positionService.findById(publish.getPositionId());
            if (position != null) {
                publish.setPositionName(position.getPositionName());
            }
        }
        return Result.success(publishRecords);
    }

    @GetMapping("/list-with-details")
    public Result<List<Publish>> listWithDetails(Integer userId, Integer positionId) {
        List<Publish> publishRecords = publishService.findByConditions(userId, positionId);
        // 为每条发布记录添加员工用户名和职位名称
        return getListResult(publishRecords);
    }

    @PostMapping("/save")
    public Result<String> save(@RequestBody Publish publish) {
        int result = publishService.save(publish);
        if (result > 0) {
            return Result.success("发布成功");
        }
        return Result.error("发布失败");
    }

    @DeleteMapping("/delete")
    public Result<String> delete(@RequestParam Integer userId, @RequestParam Integer positionId) {
        int result = publishService.delete(userId, positionId);
        if (result > 0) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}