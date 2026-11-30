package com.heritage.mapper;

import com.heritage.entity.Banner;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * 轮播图 Mapper
 */
public interface BannerMapper {

    @Select("SELECT * FROM banner ORDER BY sort ASC, id ASC")
    List<Banner> selectAll();

    @Select("SELECT * FROM banner WHERE status = 1 ORDER BY sort ASC, id ASC")
    List<Banner> selectEnabled();

    @Insert("INSERT INTO banner(heritage_id, title, image, sort, status) VALUES(#{heritageId}, #{title}, #{image}, #{sort}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Banner banner);

    @Update("UPDATE banner SET heritage_id = #{heritageId}, title = #{title}, image = #{image}, sort = #{sort}, status = #{status} WHERE id = #{id}")
    int update(Banner banner);

    @Delete("DELETE FROM banner WHERE id = #{id}")
    int deleteById(Integer id);
}
