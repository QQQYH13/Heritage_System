package com.heritage.service;

import com.heritage.common.BusinessException;
import com.heritage.common.PageResult;
import com.heritage.entity.Comment;
import com.heritage.mapper.CommentMapper;
import com.heritage.util.UserContext;
import com.heritage.vo.CommentVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 评论业务
 */
@Service
public class CommentService {

    @Resource
    private CommentMapper commentMapper;

    public void add(Integer heritageId, String content) {
        if (content == null || content.trim().isEmpty()) {
            throw new BusinessException(500, "评论内容不能为空");
        }
        Comment comment = new Comment();
        comment.setUserId(UserContext.getUserId());
        comment.setHeritageId(heritageId);
        comment.setContent(content);
        commentMapper.insert(comment);
    }

    public List<CommentVO> listByHeritage(Integer heritageId) {
        return commentMapper.selectByHeritageId(heritageId);
    }

    public PageResult<CommentVO> page(Integer heritageId, Integer page, Integer size) {
        int p = page == null || page < 1 ? 1 : page;
        int s = size == null || size < 1 ? 10 : size;
        int offset = (p - 1) * s;
        long total = commentMapper.countPage(heritageId);
        List<CommentVO> list = commentMapper.selectPage(heritageId, offset, s);
        return new PageResult<>(total, list);
    }

    public void delete(Integer id) {
        commentMapper.deleteById(id);
    }
}
