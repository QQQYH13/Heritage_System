package com.heritage.service;

import com.heritage.entity.Video;
import com.heritage.mapper.VideoMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 视频业务
 */
@Service
public class VideoService {

    @Resource
    private VideoMapper videoMapper;

    public List<Video> list() {
        return videoMapper.selectAll();
    }

    public List<Video> enabled() {
        return videoMapper.selectEnabled();
    }

    public void add(Video video) {
        if (video.getStatus() == null) {
            video.setStatus(1);
        }
        videoMapper.insert(video);
    }

    public void update(Video video) {
        videoMapper.update(video);
    }

    public void delete(Integer id) {
        videoMapper.deleteById(id);
    }
}
