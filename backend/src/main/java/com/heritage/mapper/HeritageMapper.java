package com.heritage.mapper;

import com.heritage.entity.Heritage;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * 文化遗产 Mapper
 */
public interface HeritageMapper {

    @Select("<script>SELECT * FROM heritage WHERE 1=1" +
            "<if test='categoryId != null'> AND category_id = #{categoryId}</if>" +
            "<if test='keyword != null'> AND name LIKE CONCAT('%', #{keyword}, '%')</if>" +
            "<if test='status != null'> AND status = #{status}</if>" +
            " ORDER BY id DESC LIMIT #{offset}, #{size}</script>")
    List<Heritage> selectPage(@Param("categoryId") Integer categoryId,
                              @Param("keyword") String keyword,
                              @Param("status") Integer status,
                              @Param("offset") int offset,
                              @Param("size") int size);

    @Select("<script>SELECT COUNT(*) FROM heritage WHERE 1=1" +
            "<if test='categoryId != null'> AND category_id = #{categoryId}</if>" +
            "<if test='keyword != null'> AND name LIKE CONCAT('%', #{keyword}, '%')</if>" +
            "<if test='status != null'> AND status = #{status}</if></script>")
    long countPage(@Param("categoryId") Integer categoryId,
                   @Param("keyword") String keyword,
                   @Param("status") Integer status);

    @Select("SELECT * FROM heritage WHERE id = #{id}")
    Heritage selectById(Integer id);

    @Update("UPDATE heritage SET views = views + 1 WHERE id = #{id}")
    int increaseViews(Integer id);

    @Insert("INSERT INTO heritage(category_id, name, cover, images, description, content, level, region, year, views, status) " +
            "VALUES(#{categoryId}, #{name}, #{cover}, #{images}, #{description}, #{content}, #{level}, #{region}, #{year}, #{views}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Heritage heritage);

    @Update("UPDATE heritage SET category_id = #{categoryId}, name = #{name}, cover = #{cover}, images = #{images}, " +
            "description = #{description}, content = #{content}, level = #{level}, region = #{region}, year = #{year} WHERE id = #{id}")
    int update(Heritage heritage);

    @Delete("DELETE FROM heritage WHERE id = #{id}")
    int deleteById(Integer id);

    @Update("UPDATE heritage SET status = #{status} WHERE id = #{id}")
    int updateStatus(@Param("id") Integer id, @Param("status") Integer status);
}
