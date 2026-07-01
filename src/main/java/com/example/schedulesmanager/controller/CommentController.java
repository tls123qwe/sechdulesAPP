package com.example.schedulesmanager.controller;

import com.example.schedulesmanager.dto.comment.*;
import com.example.schedulesmanager.service.CommentService;
import com.example.schedulesmanager.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;
    private final ScheduleService scheduleService;

    @PostMapping("/schedules/{scheduleId}/comments")
    public ResponseEntity<CreatCommentResponse> creatComment(
            @PathVariable Long scheduleId, @RequestBody CreatCommentRequest request){

        CreatCommentResponse response = commentService.creatComment(scheduleId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/schedules/{scheduleId}/comments")
    public ResponseEntity<List<GetCommentResponse>> getComment(@PathVariable Long scheduleId){

        List<GetCommentResponse> responses = commentService.getComment(scheduleId);

        return ResponseEntity.status(HttpStatus.OK).body(responses);
    }

    @PutMapping("/schedules/{scheduleId}/comments/{commentId}")
    public ResponseEntity<UpdateCommentResponse> updateComment(@PathVariable Long commentId, @RequestBody UpdateCommentRequest request){
        UpdateCommentResponse response = commentService.updateComment(commentId, request);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/schedules/{scheduleId}/comments/{commentId}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long commentId, @RequestBody DeleteCommentRequest request){
        commentService.deleteComment(commentId, request);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

    }
}