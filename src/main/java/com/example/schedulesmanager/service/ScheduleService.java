package com.example.schedulesmanager.service;

import com.example.schedulesmanager.dto.comment.GetCommentResponse;
import com.example.schedulesmanager.dto.schedule.*;
import com.example.schedulesmanager.entity.Comment;
import com.example.schedulesmanager.entity.Schedule;
import com.example.schedulesmanager.repository.ScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor

public class ScheduleService {

    private List<GetCommentResponse> toCommentResponses(List<Comment> comments) {
        List<GetCommentResponse> responses = new ArrayList<>();

        for (Comment comment : comments) {
            responses.add(new GetCommentResponse(
                    comment.getId(),
                    comment.getContents(),
                    comment.getWriter(),
                    comment.getCreatedAt(),
                    comment.getModifiedAt()
            ));
        }

        return responses;
    }

    private final ScheduleRepository scheduleRepository;

    @Transactional
    public CreatResponse creatSchedule(CreatRequest request) {
        Schedule schedule = new Schedule(
                request.getWriter(),
                request.getTitle(),
                request.getContents(),
                request.getPassword());

        Schedule savedSchedule = scheduleRepository.save(schedule);

        return new CreatResponse(
                savedSchedule.getId(),
                savedSchedule.getWriter(),
                savedSchedule.getTitle(),
                savedSchedule.getContents(),
                savedSchedule.getCreatedAt(),
                savedSchedule.getModifiedAt()
        );
    }

    @Transactional(readOnly = true)
    public GetResponse getOne(Long id) {
        Schedule schedule = scheduleRepository.findById(id).orElseThrow(
                () -> new IllegalStateException("없는 일정입니다."));

        List<GetCommentResponse> comments =
                toCommentResponses(schedule.getComments());

        return new GetResponse(
                schedule.getId(),
                schedule.getWriter(),
                schedule.getTitle(),
                schedule.getContents(),
                schedule.getCreatedAt(),
                schedule.getModifiedAt(),
                comments
        );
    }

    @Transactional(readOnly = true)
    public List<GetResponse> findAll() {
        List<Schedule> schedules = scheduleRepository.findAll();

        List<GetResponse> dtos = new ArrayList<>();

        for (Schedule schedule : schedules) {
            List<GetCommentResponse> comments =
                    toCommentResponses(schedule.getComments());

            dtos.add(new GetResponse(
                    schedule.getId(),
                    schedule.getWriter(),
                    schedule.getTitle(),
                    schedule.getContents(),
                    schedule.getCreatedAt(),
                    schedule.getModifiedAt(),
                    comments
            ));
        }

        return dtos;
    }

    @Transactional(readOnly = true)
    public List<GetResponse> findByWriter(String writer) {
        List<Schedule> schedules = scheduleRepository.findByWriter(writer);

        List<GetResponse> dtos = new ArrayList<>();

        for (Schedule schedule : schedules) {
            List<GetCommentResponse> comments =
                    toCommentResponses(schedule.getComments());

            dtos.add(new GetResponse(
                    schedule.getId(),
                    schedule.getWriter(),
                    schedule.getTitle(),
                    schedule.getContents(),
                    schedule.getCreatedAt(),
                    schedule.getModifiedAt(),
                    comments
            ));
        }

        return dtos;
    }

    @Transactional
    public UpdateResponse updateSchedule(Long id, UpdateRequest request) {
        Schedule schedule = scheduleRepository.findById(id).orElseThrow(
                () -> new IllegalStateException("없는 일정입니다."));

        if (!schedule.getPassword().equals(request.getPassword())){
            throw new IllegalArgumentException("비밀번호가 일지하지 않습니다.");
        }

        schedule.updateSchedule(
                request.getWriter(),
                request.getTitle(),
                request.getContents(),
                request.getPassword());

        return new UpdateResponse(
                schedule.getId(),
                schedule.getWriter(),
                schedule.getTitle(),
                schedule.getContents(),
                schedule.getCreatedAt(),
                schedule.getModifiedAt());
    }

    @Transactional
    public void deleteSchedule(Long id, String password){
        Schedule schedule = scheduleRepository.findById(id).orElseThrow(
                () -> new IllegalStateException("없는 일정입니다."));

        if (!schedule.getPassword().equals(password)) {
            throw new IllegalArgumentException("비밀번호가 일지하지 않습니다.");
        }

        scheduleRepository.deleteById(id);

    }
}
