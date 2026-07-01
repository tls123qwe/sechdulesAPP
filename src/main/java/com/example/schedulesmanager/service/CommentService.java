package com.example.schedulesmanager.service;

import com.example.schedulesmanager.dto.comment.*;
import com.example.schedulesmanager.entity.Comment;
import com.example.schedulesmanager.entity.Schedule;
import com.example.schedulesmanager.repository.CommentRepository;
import com.example.schedulesmanager.repository.ScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final ScheduleRepository scheduleRepository;

    @Transactional
    public CreatCommentResponse creatComment(Long scheduleId, CreatCommentRequest request) {
        Schedule schedule = scheduleRepository.findById(scheduleId).orElseThrow(
                () -> new IllegalStateException("없는 일정입니다."));

        long count = commentRepository.countByScheduleId(scheduleId);
        if (count >= 10) throw new IllegalStateException("댓글은 10개까지만 가능합니다.");

        Comment comment = new Comment(
                request.getWriter(),
                request.getContents(),
                request.getPassword(),
                schedule
        );

        Comment savedComment = commentRepository.save(comment);

        return new CreatCommentResponse(
                savedComment.getId(),
                savedComment.getWriter(),
                savedComment.getContents(),
                savedComment.getCreatedAt(),
                savedComment.getModifiedAt());
    }

    @Transactional(readOnly = true)
    public List<GetCommentResponse> getComment(@PathVariable Long scheduleId) {
        List<Comment> comments = commentRepository.findByScheduleId(scheduleId);

        List<GetCommentResponse> responses = new ArrayList<>();

        for (Comment comment : comments) {
            responses.add(new GetCommentResponse(
                    comment.getId(),
                    comment.getWriter(),
                    comment.getContents(),
                    comment.getCreatedAt(),
                    comment.getModifiedAt()));
        }
        return responses;
    }

    @Transactional
    public UpdateCommentResponse updateComment(Long scheduleId, UpdateCommentRequest request) {
        Comment comment = commentRepository.findById(scheduleId).orElseThrow(
                () -> new IllegalStateException("없는 일정입니다.")
        );

        comment.updateComment(
                request.getWriter(),
                request.getContents()
        );

        return new UpdateCommentResponse(
                comment.getId(),
                comment.getWriter(),
                comment.getContents(),
                comment.getCreatedAt(),
                comment.getModifiedAt()
        );
    }

    @Transactional
    public void deleteComment(Long scheduleId, DeleteCommentRequest request) {
        Comment comment = commentRepository.findById(scheduleId).orElseThrow(
                () -> new IllegalStateException("없는 일정입니다.")
        );
        commentRepository.delete(comment);
    }
}
