package com.heritage.mapper;

import com.heritage.entity.Admin;
import org.apache.ibatis.annotations.Select;

/**
 * 管理员 Mapper
 */
public interface AdminMapper {

    @Select("SELECT * FROM admin WHERE username = #{username}")
    Admin selectByUsername(String username);
}
