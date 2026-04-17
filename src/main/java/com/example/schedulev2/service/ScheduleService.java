package com.example.schedulev2.service;

import com.example.schedulev2.dto.ScheduleGetAllResponse;
import com.example.schedulev2.dto.ScheduleGetResponse;
import com.example.schedulev2.dto.ScheduleSaveRequest;
import com.example.schedulev2.dto.ScheduleSaveResponse;
import com.example.schedulev2.entity.Schedule;
import com.example.schedulev2.repository.ScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;

    @Transactional
    public ScheduleSaveResponse save(ScheduleSaveRequest request) {
        Schedule schedule = new Schedule(
                request.getTitle(),
                request.getContent(),
                request.getAuthor(),
                request.getPassword()

        );
        Schedule saveSchedule = scheduleRepository.save(schedule);

        return new ScheduleSaveResponse(
                saveSchedule.getId(),
                saveSchedule.getTitle(),
                saveSchedule.getContent(),
                saveSchedule.getAuthor(),
                saveSchedule.getCreatedAt(),
                saveSchedule.getModifiedAt()
        );
    }

    @Transactional(readOnly = true)
    public List<ScheduleGetAllResponse> findAll(String author) {
        //author가 없는 경우
        if (author == null) {
            List<Schedule> schedules = scheduleRepository.findAllByOrderByModifiedAt();
            return schedules.stream()
                    .map(schedule -> new ScheduleGetAllResponse(
                            schedule.getId(),
                            schedule.getTitle(),
                            schedule.getContent(),
                            schedule.getAuthor(),
                            schedule.getCreatedAt(),
                            schedule.getModifiedAt()
                    )).toList();
        }
        //author가 있는 경우
        List<Schedule> schedulesByAuthor = scheduleRepository.findAllByAuthorOrderByModifiedAt(author);
        List<ScheduleGetAllResponse> dtos = new ArrayList<>();
        for (Schedule schedule : schedulesByAuthor) {
            ScheduleGetAllResponse dto = new ScheduleGetAllResponse(
                    schedule.getId(),
                    schedule.getTitle(),
                    schedule.getContent(),
                    schedule.getAuthor(),
                    schedule.getCreatedAt(),
                    schedule.getModifiedAt()
            );
            dtos.add(dto);
        }
        return dtos;
    }

    @Transactional(readOnly = true)
    public ScheduleGetResponse findOne(Long scheduleId) {
        Schedule schedule = scheduleRepository.findById(scheduleId).orElseThrow(
                () -> new IllegalStateException("존재하지 않는 일정입니다.")
        );
        return new ScheduleGetResponse(
                schedule.getId(),
                schedule.getTitle(),
                schedule.getContent(),
                schedule.getAuthor(),
                schedule.getCreatedAt(),
                schedule.getModifiedAt()
        );
    }

}
