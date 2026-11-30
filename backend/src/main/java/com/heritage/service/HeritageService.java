package com.heritage.service;

import com.heritage.common.BusinessException;
import com.heritage.common.PageResult;
import com.heritage.entity.Heritage;
import com.heritage.mapper.HeritageMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 文化遗产业务
 */
@Service
public class HeritageService {

    @Resource
    private HeritageMapper heritageMapper;

    public PageResult<Heritage> page(Integer categoryId, String keyword, Integer status, Integer page, Integer size) {
        int p = page == null || page < 1 ? 1 : page;
        int s = size == null || size < 1 ? 10 : size;
        int offset = (p - 1) * s;
        long total = heritageMapper.countPage(categoryId, keyword, status);
        List<Heritage> list = heritageMapper.selectPage(categoryId, keyword, status, offset, s);
        return new PageResult<>(total, list);
    }

    public Heritage detail(Integer id) {
        Heritage heritage = heritageMapper.selectById(id);
        if (heritage == null) {
            throw new BusinessException(404, "项目不存在");
        }
        heritageMapper.increaseViews(id);
        heritage.setViews(heritage.getViews() == null ? 1 : heritage.getViews() + 1);
        return heritage;
    }

    public void add(Heritage heritage) {
        if (heritage.getViews() == null) {
            heritage.setViews(0);
        }
        if (heritage.getStatus() == null) {
            heritage.setStatus(1);
        }
        heritageMapper.insert(heritage);
    }

    public void update(Heritage heritage) {
        heritageMapper.update(heritage);
    }

    public void delete(Integer id) {
        heritageMapper.deleteById(id);
    }

    public void updateStatus(Integer id, Integer status) {
        heritageMapper.updateStatus(id, status);
    }
}
