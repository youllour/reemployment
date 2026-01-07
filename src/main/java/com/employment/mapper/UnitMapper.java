package com.employment.mapper;

import com.employment.emptity.Unit;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UnitMapper {
    
    @Select("SELECT * FROM unit")
    List<Unit> findAll();
    
    @Select("SELECT * FROM unit WHERE unit_id = #{unitId}")
    Unit findById(Integer unitId);
    
    @Insert("INSERT INTO unit(unit_name, unit_address) VALUES(#{unitName}, #{unitAddress})")
    @Options(useGeneratedKeys = true, keyProperty = "unitId")
    int insert(Unit unit);
    
    @Update("UPDATE unit SET unit_name=#{unitName}, unit_address=#{unitAddress} WHERE unit_id=#{unitId}")
    int update(Unit unit);
    
    @Delete("DELETE FROM unit WHERE unit_id = #{unitId}")
    int delete(Integer unitId);
}
