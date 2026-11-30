package com.heritage.service;

import com.heritage.mapper.FavoriteMapper;
import com.heritage.util.UserContext;
import com.heritage.vo.FavoriteVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 收藏业务
 */
@Service
public class FavoriteService {

    @Resource
    private FavoriteMapper favoriteMapper;

    public void add(Integer heritageId) {
        Integer userId = UserContext.getUserId();
        if (favoriteMapper.selectByUserAndHeritage(userId, heritageId) == null) {
            favoriteMapper.insert(userId, heritageId);
        }
    }

    public void remove(Integer heritageId) {
        favoriteMapper.deleteByUserAndHeritage(UserContext.getUserId(), heritageId);
    }

    public boolean check(Integer heritageId) {
        return favoriteMapper.selectByUserAndHeritage(UserContext.getUserId(), heritageId) != null;
    }

    public List<FavoriteVO> myList() {
        return favoriteMapper.selectByUserId(UserContext.getUserId());
    }
}
