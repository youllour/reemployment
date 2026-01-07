package com.employment.controller;

import com.employment.common.Result;
import com.employment.emptity.HireRecord;
import com.employment.emptity.Position;
import com.employment.service.impl.HireRecordServiceImpl;
import com.employment.service.impl.PositionServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/hire")
public class HireRecordController {
    
    @Autowired
    private HireRecordServiceImpl hireRecordService;
    
    @Autowired
    private PositionServiceImpl positionService;
    
    @GetMapping("/list")
    public Result<List<HireRecord>> list(Integer jobSeekerId, Integer positionId, String hireDate) {
        List<HireRecord> hireRecords = hireRecordService.findWithDisplayInfo(jobSeekerId, positionId, hireDate);
        return Result.success(hireRecords);
    }
    
    @GetMapping("/{id}")
    public Result<HireRecord> getById(@PathVariable Integer id) {
        return Result.success(hireRecordService.findById(id));
    }
    
    @PostMapping("/save")
    public Result<String> save(@RequestBody HireRecord hireRecord) {
        int result = hireRecordService.save(hireRecord);
        if (result > 0) {
            // 更新职位表中的已录用人数
            updatePositionHiredNum(hireRecord.getPositionId());
            return Result.success("录用成功");
        }
        return Result.error("录用失败");
    }
    
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        // 获取要删除的录用记录，以便获取职位ID
        HireRecord hireRecord = hireRecordService.findById(id);
        if (hireRecord == null) {
            return Result.error("录用记录不存在");
        }
        
        Integer positionId = hireRecord.getPositionId();
        Position position = positionService.findById(positionId);
        int result = hireRecordService.delete(id);
        if (result > 0 && position != null) {
            // 更新职位表中的已录用人数
            Integer positionHiredNum = position.getHiredNum();
            position.setHiredNum(positionHiredNum-1);
            positionService.save(position);
            return Result.success("删除成功");

        }
        return Result.error("删除失败");
    }
    
    // 求职者应聘职位
    @PostMapping("/apply")
    public Result<String> applyPosition(@RequestParam Integer jobSeekerId, @RequestParam Integer positionId) {
        // 检查是否已经申请过该职位
        if (hireRecordService.findByJobSeekerAndPosition(jobSeekerId, positionId) != null) {
            return Result.error("您已经申请过该职位，不能重复申请");
        }
        
        // 检查职位是否存在
        Position position = positionService.findById(positionId);
        if (position == null) {
            return Result.error("职位不存在");
        }
        
        // 检查职位是否还在招聘中
        if (!"招聘中".equals(position.getStatus())) {
            return Result.error("该职位已停止招聘");
        }
        
        // 创建应聘记录
        HireRecord hireRecord = new HireRecord();
        hireRecord.setJobSeekerId(jobSeekerId);
        hireRecord.setPositionId(positionId);
        hireRecord.setHireDate(LocalDate.now());
        
        int result = hireRecordService.save(hireRecord);
        if (result > 0) {
            Integer positionHiredNum = position.getHiredNum();
            position.setHiredNum(positionHiredNum+1);
            positionService.save(position);
            return Result.success("应聘成功");
        }
        return Result.error("应聘失败");
    }

    // 更新职位表中的已录用人数
    private void updatePositionHiredNum(Integer positionId) {
        // 获取该职位的所有录用记录数量
        List<HireRecord> hireRecords = hireRecordService.findByConditions(null, positionId, null);
        Integer hiredNum = hireRecords.size();

        // 更新职位表中的已录用人数
        Position position = positionService.findById(positionId);
        if (position != null) {
            position.setHiredNum(hiredNum);
            positionService.save(position);
        }
    }
}