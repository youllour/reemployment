package com.employment.controller;

import com.employment.common.Result;
import com.employment.emptity.Position;
import com.employment.service.impl.PositionServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/position")
public class PositionController {
    
    @Autowired
    private PositionServiceImpl positionService;
    
    @GetMapping("/list")
    public Result<List<Position>> list(String positionName, String positionType, String status) {
        List<Position> positions = positionService.findByConditions(positionName, positionType, status);
        return Result.success(positions);
    }
    
    @GetMapping("/{id}")
    public Result<Position> getById(@PathVariable Integer id) {
        return Result.success(positionService.findById(id));
    }
    
    @PostMapping("/save")
    public Result<String> save(@RequestBody Position position) {
        int result = positionService.save(position);
        if (result > 0) {
            return Result.success("保存成功");
        }
        return Result.error("保存失败");
    }
    
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        int result = positionService.delete(id);
        if (result > 0) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}
