package com.heritage.mapper;

import com.heritage.entity.Signup;
import com.heritage.vo.SignupVO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * 活动报名 Mapper
 */
public interface SignupMapper {

    @Insert("INSERT INTO signup(activity_id, user_id, name, phone, remark, status) " +
            "VALUES(#{activityId}, #{userId}, #{name}, #{phone}, #{remark}, 0)")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Signup signup);

    @Select("SELECT * FROM signup WHERE activity_id = #{activityId} AND user_id = #{userId}")
    Signup selectByActivityAndUser(@Param("activityId") Integer activityId, @Param("userId") Integer userId);

    @Select("<script>SELECT s.*, a.title AS activity_title, u.username AS username, u.nickname AS nickname " +
            "FROM signup s LEFT JOIN activity a ON s.activity_id = a.id LEFT JOIN `user` u ON s.user_id = u.id WHERE 1=1" +
            "<if test='activityId != null'> AND s.activity_id = #{activityId}</if>" +
            "<if test='status != null'> AND s.status = #{status}</if>" +
            " ORDER BY s.id DESC LIMIT #{offset}, #{size}</script>")
    List<SignupVO> selectPage(@Param("activityId") Integer activityId,
                              @Param("status") Integer status,
                              @Param("offset") int offset,
                              @Param("size") int size);

    @Select("<script>SELECT COUNT(*) FROM signup s WHERE 1=1" +
            "<if test='activityId != null'> AND s.activity_id = #{activityId}</if>" +
            "<if test='status != null'> AND s.status = #{status}</if></script>")
    long countPage(@Param("activityId") Integer activityId, @Param("status") Integer status);

    @Select("SELECT s.*, a.title AS activity_title FROM signup s LEFT JOIN activity a ON s.activity_id = a.id " +
            "WHERE s.user_id = #{userId} ORDER BY s.id DESC")
    List<SignupVO> selectByUserId(Integer userId);

    @Update("UPDATE signup SET status = #{status} WHERE id = #{id}")
    int updateStatus(@Param("id") Integer id, @Param("status") Integer status);
}
