package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Comment;
import com.examly.springapp.repository.CommentRepository;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentRepository repository;

    @Override
    public Comment addComment(Comment comment) {
        return repository.save(comment);
    }

    @Override
    public List<Comment> getCommentsByTaskId(Long taskId) {
        return repository.findByTask_Id(taskId);
    }
}
