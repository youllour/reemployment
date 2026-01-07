package com.employment.mapper;

import com.employment.emptity.HireRecord;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface HireRecordMapper {
    
    @Select("SELECT * FROM hire_record")
    List<HireRecord> findAll();
    
    @Select("SELECT * FROM hire_record WHERE hire_id = #{hireId}")
    HireRecord findById(Integer hireId);
    
    @Insert("INSERT INTO hire_record(job_seeker_id, position_id, hire_date) " +
            "VALUES(#{jobSeekerId}, #{positionId}, #{hireDate})")
    @Options(useGeneratedKeys = true, keyProperty = "hireId")
    int insert(HireRecord hireRecord);
    
    @Delete("DELETE FROM hire_record WHERE hire_id = #{hireId}")
    int delete(Integer hireId);
    
    List<HireRecord> findByConditions(@Param("jobSeekerId") Integer jobSeekerId, 
                                   @Param("positionId") Integer positionId, 
                                   @Param("hireDate") String hireDate);
    
    @Select("SELECT * FROM hire_record WHERE job_seeker_id = #{jobSeekerId} AND position_id = #{positionId}")
    HireRecord findByJobSeekerAndPosition(@Param("jobSeekerId") Integer jobSeekerId, @Param("positionId") Integer positionId);
}
