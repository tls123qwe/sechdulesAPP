package com.example.schedulesmanager.dto.schedule;

import com.example.schedulesmanager.dto.comment.GetCommentResponse;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;


@Getter
public class GetResponse {
    private final Long id;
    private final String writer;
    private final String title;
    private final String contents;
    private final LocalDateTime createdAt;
    private final LocalDateTime modifiedAt;

    private final List<GetCommentResponse> comments;

    public GetResponse(Long id, String writer, String title, String contents, LocalDateTime createdAt, LocalDateTime modifiedAt, List<GetCommentResponse> comments) {
        this.id = id;
        this.writer = writer;
        this.title = title;
        this.contents = contents;
        this.createdAt = createdAt;
        this.modifiedAt = modifiedAt;
        this.comments = comments;
    }
}
