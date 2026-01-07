package com.employment.controller;

import com.employment.common.Result;
import com.employment.emptity.Unit;
import com.employment.service.impl.UnitServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/unit")
public class UnitController {
    
    @Autowired
    private UnitServiceImpl unitService;
    
    @GetMapping("/list")
    public Result<List<Unit>> list() {
        return Result.success(unitService.findAll());
    }
    
    @GetMapping("/{id}")
    public Result<Unit> getById(@PathVariable Integer id) {
        return Result.success(unitService.findById(id));
    }
    
    @PostMapping("/save")
    public Result<String> save(@RequestBody Unit unit) {
        int result = unitService.save(unit);
        if (result > 0) {
            return Result.success("保存成功");
        }
        return Result.error("保存失败");
    }
    
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        int result = unitService.delete(id);
        if (result > 0) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}
