package com.heritage.mapper;

import com.heritage.entity.Activity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * 活动 Mapper
 */
public interface ActivityMapper {

    @Select("<script>SELECT * FROM activity WHERE 1=1" +
            "<if test='keyword != null'> AND title LIKE CONCAT('%', #{keyword}, '%')</if>" +
            "<if test='status != null'> AND status = #{status}</if>" +
            " ORDER BY id DESC LIMIT #{offset}, #{size}</script>")
    List<Activity> selectPage(@Param("keyword") String keyword,
                              @Param("status") Integer status,
                              @Param("offset") int offset,
                              @Param("size") int size);

    @Select("<script>SELECT COUNT(*) FROM activity WHERE 1=1" +
            "<if test='keyword != null'> AND title LIKE CONCAT('%', #{keyword}, '%')</if>" +
            "<if test='status != null'> AND status = #{status}</if></script>")
    long countPage(@Param("keyword") String keyword, @Param("status") Integer status);

    @Select("SELECT * FROM activity WHERE id = #{id}")
    Activity selectById(Integer id);

    @Insert("INSERT INTO activity(title, cover, content, start_time, end_time, signup_start, signup_end, location, capacity, signup_count, status) " +
            "VALUES(#{title}, #{cover}, #{content}, #{startTime}, #{endTime}, #{signupStart}, #{signupEnd}, #{location}, #{capacity}, #{signupCount}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Activity activity);

    @Update("UPDATE activity SET title = #{title}, cover = #{cover}, content = #{content}, start_time = #{startTime}, " +
            "end_time = #{endTime}, signup_start = #{signupStart}, signup_end = #{signupEnd}, location = #{location}, capacity = #{capacity} WHERE id = #{id}")
    int update(Activity activity);

    @Delete("DELETE FROM activity WHERE id = #{id}")
    int deleteById(Integer id);

    @Update("UPDATE activity SET status = #{status} WHERE id = #{id}")
    int updateStatus(@Param("id") Integer id, @Param("status") Integer status);

    @Update("UPDATE activity SET signup_count = signup_count + 1 WHERE id = #{id}")
    int increaseSignupCount(Integer id);
}
