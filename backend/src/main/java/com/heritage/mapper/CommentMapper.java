package com.heritage.mapper;

import com.heritage.entity.Comment;
import com.heritage.vo.CommentVO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 评论 Mapper
 */
public interface CommentMapper {

    @Insert("INSERT INTO `comment`(user_id, heritage_id, content, status) VALUES(#{userId}, #{heritageId}, #{content}, 1)")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Comment comment);

    @Select("SELECT c.*, u.username AS username, u.nickname AS nickname, u.avatar AS avatar " +
            "FROM `comment` c LEFT JOIN `user` u ON c.user_id = u.id " +
            "WHERE c.heritage_id = #{heritageId} AND c.status = 1 ORDER BY c.id DESC")
    List<CommentVO> selectByHeritageId(Integer heritageId);

    @Select("<script>SELECT c.*, u.username AS username, u.nickname AS nickname, h.name AS heritage_name " +
            "FROM `comment` c LEFT JOIN `user` u ON c.user_id = u.id LEFT JOIN heritage h ON c.heritage_id = h.id WHERE 1=1" +
            "<if test='heritageId != null'> AND c.heritage_id = #{heritageId}</if>" +
            " ORDER BY c.id DESC LIMIT #{offset}, #{size}</script>")
    List<CommentVO> selectPage(@Param("heritageId") Integer heritageId,
                               @Param("offset") int offset,
                               @Param("size") int size);

    @Select("<script>SELECT COUNT(*) FROM `comment` c WHERE 1=1" +
            "<if test='heritageId != null'> AND c.heritage_id = #{heritageId}</if></script>")
    long countPage(@Param("heritageId") Integer heritageId);

    @Delete("DELETE FROM `comment` WHERE id = #{id}")
    int deleteById(Integer id);
}
