package com.heritage.mapper;

import com.heritage.entity.Notice;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * 公告 Mapper
 */
public interface NoticeMapper {

    @Select("SELECT * FROM notice ORDER BY id DESC")
    List<Notice> selectAll();

    @Select("SELECT * FROM notice WHERE status = 1 ORDER BY id DESC")
    List<Notice> selectEnabled();

    @Select("SELECT * FROM notice WHERE id = #{id}")
    Notice selectById(Integer id);

    @Insert("INSERT INTO notice(title, content, cover, status) VALUES(#{title}, #{content}, #{cover}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Notice notice);

    @Update("UPDATE notice SET title = #{title}, content = #{content}, cover = #{cover}, status = #{status} WHERE id = #{id}")
    int update(Notice notice);

    @Delete("DELETE FROM notice WHERE id = #{id}")
    int deleteById(Integer id);
}
