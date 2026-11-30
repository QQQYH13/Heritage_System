package com.heritage.mapper;

import com.heritage.vo.NameValueVO;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 统计 Mapper（看板聚合查询）
 */
public interface StatsMapper {

    @Select("SELECT COUNT(*) FROM heritage")
    Long countHeritage();

    @Select("SELECT COUNT(*) FROM category")
    Long countCategory();

    @Select("SELECT COUNT(*) FROM news")
    Long countNews();

    @Select("SELECT COUNT(*) FROM activity")
    Long countActivity();

    @Select("SELECT COUNT(*) FROM signup")
    Long countSignup();

    @Select("SELECT COUNT(*) FROM `comment`")
    Long countComment();

    @Select("SELECT COUNT(*) FROM feedback")
    Long countFeedback();

    @Select("SELECT COUNT(*) FROM `user`")
    Long countUser();

    @Select("SELECT COUNT(*) FROM signup WHERE status = 0")
    Long countPendingSignup();

    @Select("SELECT COUNT(*) FROM feedback WHERE status = 0")
    Long countPendingFeedback();

    @Select("SELECT c.name AS name, COUNT(h.id) AS value FROM category c " +
            "LEFT JOIN heritage h ON h.category_id = c.id " +
            "GROUP BY c.id, c.name ORDER BY c.sort")
    List<NameValueVO> categoryDist();

    @Select("SELECT level AS name, COUNT(*) AS value FROM heritage " +
            "WHERE level IS NOT NULL AND level != '' GROUP BY level")
    List<NameValueVO> levelDist();

    @Select("SELECT name, views AS value FROM heritage ORDER BY views DESC LIMIT 5")
    List<NameValueVO> topHeritage();

    @Select("SELECT CASE status WHEN 0 THEN '待审核' WHEN 1 THEN '已通过' WHEN 2 THEN '已拒绝' ELSE '未知' END AS name, " +
            "COUNT(*) AS value FROM signup GROUP BY status")
    List<NameValueVO> signupDist();
}
