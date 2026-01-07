package com.employment.mapper;

import com.employment.emptity.Position;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PositionMapper {
    
    @Select("SELECT p.*, u.unit_name, u.unit_address FROM job_position p,unit u " +
            "WHERE p.unit_id = u.unit_id")
    @Results({
        @Result(property = "positionId", column = "position_id"),
        @Result(property = "positionType", column = "position_type"),
        @Result(property = "positionName", column = "position_name"),
        @Result(property = "requiredNum", column = "required_num"),
        @Result(property = "hiredNum", column = "hired_num"),
        @Result(property = "positionRequirement", column = "position_requirement"),
        @Result(property = "unitId", column = "unit_id"),
        @Result(property = "status", column = "status"),
        @Result(property = "unit.unitId", column = "unit_id"),
        @Result(property = "unit.unitName", column = "unit_name"),
        @Result(property = "unit.unitAddress", column = "unit_address")
    })
    List<Position> findAll();
    
    @Select("SELECT p.*, u.unit_name, u.unit_address FROM job_position p " +
            "LEFT JOIN unit u ON p.unit_id = u.unit_id WHERE p.position_id = #{positionId}")
    @Results({
        @Result(property = "positionId", column = "position_id"),
        @Result(property = "positionType", column = "position_type"),
        @Result(property = "positionName", column = "position_name"),
        @Result(property = "requiredNum", column = "required_num"),
        @Result(property = "hiredNum", column = "hired_num"),
        @Result(property = "positionRequirement", column = "position_requirement"),
        @Result(property = "unitId", column = "unit_id"),
        @Result(property = "status", column = "status"),
        @Result(property = "unit.unitId", column = "unit_id"),
        @Result(property = "unit.unitName", column = "unit_name"),
        @Result(property = "unit.unitAddress", column = "unit_address")
    })
    Position findById(Integer positionId);
    
    @Insert("INSERT INTO job_position(position_type, position_name, required_num, hired_num, " +
            "position_requirement, unit_id, status) VALUES(#{positionType}, #{positionName}, " +
            "#{requiredNum}, #{hiredNum}, #{positionRequirement}, #{unitId}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "positionId")
    int insert(Position position);
    
    @Update("UPDATE job_position SET position_type=#{positionType}, position_name=#{positionName}, " +
            "required_num=#{requiredNum}, hired_num=#{hiredNum}, position_requirement=#{positionRequirement}, " +
            "status=#{status} WHERE position_id=#{positionId}")
    int update(Position position);
    
    @Delete("DELETE FROM job_position WHERE position_id = #{positionId}")
    int delete(Integer positionId);
    
    List<Position> findByConditions(@Param("positionName") String positionName, 
                                   @Param("positionType") String positionType, 
                                   @Param("status") String status);
}
