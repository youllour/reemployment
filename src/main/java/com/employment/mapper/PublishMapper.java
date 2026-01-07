package com.employment.mapper;

import com.employment.emptity.Publish;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PublishMapper {

    List<Publish> findAll();

    List<Publish> findByConditions(@Param("userId") Integer userId, @Param("positionId") Integer positionId);

    @Insert("INSERT INTO publish(user_id, position_id, publish_time) VALUES(#{userId}, #{positionId}, #{publishTime})")
    int insert(Publish publish);

    @Delete("DELETE FROM publish WHERE user_id = #{userId} AND position_id = #{positionId}")
    int delete(@Param("userId") Integer userId, @Param("positionId") Integer positionId);
}