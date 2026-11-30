package com.heritage.service;

import com.heritage.common.BusinessException;
import com.heritage.entity.Notice;
import com.heritage.mapper.NoticeMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 公告业务
 */
@Service
public class NoticeService {

    @Resource
    private NoticeMapper noticeMapper;

    public List<Notice> list() {
        return noticeMapper.selectAll();
    }

    public List<Notice> enabled() {
        return noticeMapper.selectEnabled();
    }

    public Notice detail(Integer id) {
        Notice notice = noticeMapper.selectById(id);
        if (notice == null) {
            throw new BusinessException(404, "公告不存在");
        }
        return notice;
    }

    public void add(Notice notice) {
        if (notice.getStatus() == null) {
            notice.setStatus(1);
        }
        noticeMapper.insert(notice);
    }

    public void update(Notice notice) {
        noticeMapper.update(notice);
    }

    public void delete(Integer id) {
        noticeMapper.deleteById(id);
    }
}
