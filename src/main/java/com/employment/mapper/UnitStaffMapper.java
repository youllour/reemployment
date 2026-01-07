package com.employment.mapper;

import com.employment.emptity.UnitStaff;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UnitStaffMapper {
    
    @Select("SELECT * FROM unit_staff")
    List<UnitStaff> findAll();
    
    @Select("SELECT * FROM unit_staff WHERE user_id = #{userId}")
    UnitStaff findById(Integer userId);
    
    @Select("SELECT * FROM unit_staff WHERE user_name = #{username} AND user_password = #{userPassword}")
    UnitStaff login(@Param("username") String username, @Param("userPassword") String userPassword);
    
    @Insert("INSERT INTO unit_staff(user_name, user_password, gender, age, unit_id) " +
            "VALUES(#{username}, #{userPassword}, #{gender}, #{age}, #{unitId})")
    @Options(useGeneratedKeys = true, keyProperty = "userId")
    int insert(UnitStaff unitStaff);
    
    @Update("UPDATE unit_staff SET user_name=#{username}, gender=#{gender}, age=#{age}, " +
            "unit_id=#{unitId} WHERE user_id=#{userId}")
    int update(UnitStaff unitStaff);
    
    @Delete("DELETE FROM unit_staff WHERE user_id = #{userId}")
    int delete(Integer userId);
}
