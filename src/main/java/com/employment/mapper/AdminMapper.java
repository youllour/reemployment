package com.employment.mapper;

import com.employment.emptity.Admin;
import org.apache.ibatis.annotations.*;

@Mapper
public interface AdminMapper {
    
    @Select("SELECT * FROM admin WHERE admin_name = #{adminName} AND admin_password = #{adminPassword}")
    Admin login(@Param("adminName") String adminName, @Param("adminPassword") String adminPassword);
    
    @Select("SELECT * FROM admin WHERE admin_id = #{adminId}")
    Admin findById(Integer adminId);
}
