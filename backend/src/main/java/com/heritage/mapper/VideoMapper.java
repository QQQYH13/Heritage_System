package com.heritage.mapper;

import com.heritage.entity.Video;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * 视频 Mapper
 */
public interface VideoMapper {

    @Select("SELECT * FROM video ORDER BY id DESC")
    List<Video> selectAll();

    @Select("SELECT * FROM video WHERE status = 1 ORDER BY id DESC")
    List<Video> selectEnabled();

    @Insert("INSERT INTO video(title, cover, url, description, status) VALUES(#{title}, #{cover}, #{url}, #{description}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Video video);

    @Update("UPDATE video SET title = #{title}, cover = #{cover}, url = #{url}, description = #{description}, status = #{status} WHERE id = #{id}")
    int update(Video video);

    @Delete("DELETE FROM video WHERE id = #{id}")
    int deleteById(Integer id);
}
