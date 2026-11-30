package com.heritage.mapper;

import com.heritage.entity.Feedback;
import com.heritage.vo.FeedbackVO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * 意见反馈 Mapper
 */
public interface FeedbackMapper {

    @Insert("INSERT INTO feedback(user_id, content, status) VALUES(#{userId}, #{content}, 0)")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Feedback feedback);

    @Select("<script>SELECT f.*, u.username AS username, u.nickname AS nickname " +
            "FROM feedback f LEFT JOIN `user` u ON f.user_id = u.id WHERE 1=1" +
            "<if test='status != null'> AND f.status = #{status}</if>" +
            " ORDER BY f.id DESC LIMIT #{offset}, #{size}</script>")
    List<FeedbackVO> selectPage(@Param("status") Integer status,
                                @Param("offset") int offset,
                                @Param("size") int size);

    @Select("<script>SELECT COUNT(*) FROM feedback f WHERE 1=1" +
            "<if test='status != null'> AND f.status = #{status}</if></script>")
    long countPage(@Param("status") Integer status);

    @Select("SELECT f.*, u.username AS username, u.nickname AS nickname " +
            "FROM feedback f LEFT JOIN `user` u ON f.user_id = u.id WHERE f.user_id = #{userId} ORDER BY f.id DESC")
    List<FeedbackVO> selectByUserId(Integer userId);

    @Update("UPDATE feedback SET reply = #{reply}, reply_time = NOW(), status = 1 WHERE id = #{id}")
    int reply(@Param("id") Integer id, @Param("reply") String reply);
}
