package com.heritage.service;

import com.heritage.common.BusinessException;
import com.heritage.common.PageResult;
import com.heritage.entity.News;
import com.heritage.mapper.NewsMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 资讯业务
 */
@Service
public class NewsService {

    @Resource
    private NewsMapper newsMapper;

    public PageResult<News> page(String keyword, Integer status, Integer page, Integer size) {
        int p = page == null || page < 1 ? 1 : page;
        int s = size == null || size < 1 ? 10 : size;
        int offset = (p - 1) * s;
        long total = newsMapper.countPage(keyword, status);
        List<News> list = newsMapper.selectPage(keyword, status, offset, s);
        return new PageResult<>(total, list);
    }

    public News detail(Integer id) {
        News news = newsMapper.selectById(id);
        if (news == null) {
            throw new BusinessException(404, "资讯不存在");
        }
        newsMapper.increaseViews(id);
        news.setViews(news.getViews() == null ? 1 : news.getViews() + 1);
        return news;
    }

    public void add(News news) {
        if (news.getViews() == null) {
            news.setViews(0);
        }
        if (news.getStatus() == null) {
            news.setStatus(1);
        }
        newsMapper.insert(news);
    }

    public void update(News news) {
        newsMapper.update(news);
    }

    public void delete(Integer id) {
        newsMapper.deleteById(id);
    }

    public void updateStatus(Integer id, Integer status) {
        newsMapper.updateStatus(id, status);
    }
}
