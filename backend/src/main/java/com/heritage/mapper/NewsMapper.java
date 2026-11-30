package com.heritage.mapper;

import com.heritage.entity.News;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * 资讯 Mapper
 */
public interface NewsMapper {

    @Select("<script>SELECT * FROM news WHERE 1=1" +
            "<if test='keyword != null'> AND title LIKE CONCAT('%', #{keyword}, '%')</if>" +
            "<if test='status != null'> AND status = #{status}</if>" +
            " ORDER BY id DESC LIMIT #{offset}, #{size}</script>")
    List<News> selectPage(@Param("keyword") String keyword,
                          @Param("status") Integer status,
                          @Param("offset") int offset,
                          @Param("size") int size);

    @Select("<script>SELECT COUNT(*) FROM news WHERE 1=1" +
            "<if test='keyword != null'> AND title LIKE CONCAT('%', #{keyword}, '%')</if>" +
            "<if test='status != null'> AND status = #{status}</if></script>")
    long countPage(@Param("keyword") String keyword, @Param("status") Integer status);

    @Select("SELECT * FROM news WHERE id = #{id}")
    News selectById(Integer id);

    @Update("UPDATE news SET views = views + 1 WHERE id = #{id}")
    int increaseViews(Integer id);

    @Insert("INSERT INTO news(title, cover, summary, content, author, views, status) " +
            "VALUES(#{title}, #{cover}, #{summary}, #{content}, #{author}, #{views}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(News news);

    @Update("UPDATE news SET title = #{title}, cover = #{cover}, summary = #{summary}, content = #{content}, author = #{author} WHERE id = #{id}")
    int update(News news);

    @Delete("DELETE FROM news WHERE id = #{id}")
    int deleteById(Integer id);

    @Update("UPDATE news SET status = #{status} WHERE id = #{id}")
    int updateStatus(@Param("id") Integer id, @Param("status") Integer status);
}
