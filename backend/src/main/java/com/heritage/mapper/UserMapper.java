package com.heritage.mapper;

import com.heritage.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

/**
 * 用户 Mapper
 */
public interface UserMapper {

    @Select("SELECT * FROM `user` WHERE username = #{username}")
    User selectByUsername(String username);

    @Select("SELECT * FROM `user` WHERE id = #{id}")
    User selectById(Integer id);

    @Insert("INSERT INTO `user`(username, password, nickname, avatar, phone, email, sex, status) " +
            "VALUES(#{username}, #{password}, #{nickname}, #{avatar}, #{phone}, #{email}, #{sex}, 1)")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);
}
