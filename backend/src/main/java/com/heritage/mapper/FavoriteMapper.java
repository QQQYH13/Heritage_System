package com.heritage.mapper;

import com.heritage.entity.Favorite;
import com.heritage.vo.FavoriteVO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 收藏 Mapper
 */
public interface FavoriteMapper {

    @Insert("INSERT INTO favorite(user_id, heritage_id) VALUES(#{userId}, #{heritageId})")
    int insert(@Param("userId") Integer userId, @Param("heritageId") Integer heritageId);

    @Delete("DELETE FROM favorite WHERE user_id = #{userId} AND heritage_id = #{heritageId}")
    int deleteByUserAndHeritage(@Param("userId") Integer userId, @Param("heritageId") Integer heritageId);

    @Select("SELECT * FROM favorite WHERE user_id = #{userId} AND heritage_id = #{heritageId}")
    Favorite selectByUserAndHeritage(@Param("userId") Integer userId, @Param("heritageId") Integer heritageId);

    @Select("SELECT f.id, f.user_id, f.heritage_id, f.create_time, h.name AS heritage_name, h.cover AS cover, " +
            "h.level AS level, h.region AS region " +
            "FROM favorite f LEFT JOIN heritage h ON f.heritage_id = h.id WHERE f.user_id = #{userId} ORDER BY f.id DESC")
    List<FavoriteVO> selectByUserId(Integer userId);
}
