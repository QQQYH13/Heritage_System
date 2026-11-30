package com.heritage.service;

import com.heritage.entity.Banner;
import com.heritage.mapper.BannerMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 轮播图业务
 */
@Service
public class BannerService {

    @Resource
    private BannerMapper bannerMapper;

    public List<Banner> list() {
        return bannerMapper.selectAll();
    }

    public List<Banner> enabled() {
        return bannerMapper.selectEnabled();
    }

    public void add(Banner banner) {
        if (banner.getSort() == null) {
            banner.setSort(0);
        }
        if (banner.getStatus() == null) {
            banner.setStatus(1);
        }
        bannerMapper.insert(banner);
    }

    public void update(Banner banner) {
        bannerMapper.update(banner);
    }

    public void delete(Integer id) {
        bannerMapper.deleteById(id);
    }
}
