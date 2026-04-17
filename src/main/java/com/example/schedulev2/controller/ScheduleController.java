package com.example.schedulev2.controller;

import com.example.schedulev2.dto.ScheduleGetAllResponse;
import com.example.schedulev2.dto.ScheduleGetResponse;
import com.example.schedulev2.dto.ScheduleSaveRequest;
import com.example.schedulev2.dto.ScheduleSaveResponse;
import com.example.schedulev2.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ScheduleController {

    private final ScheduleService scheduleService;

    @PostMapping("/schedules")
    public ResponseEntity<ScheduleSaveResponse> create(
            @RequestBody ScheduleSaveRequest request
    ) {
       return ResponseEntity.status(HttpStatus.CREATED).body(scheduleService.save(request));
    }

    @GetMapping("/schedules")
    public ResponseEntity<List<ScheduleGetAllResponse>> getAll(
            @RequestParam(required=false) String author
    ){
        return  ResponseEntity.status(HttpStatus.OK).body(scheduleService.findAll(author));
    }

    @GetMapping("/schedules/{scheduleId}")
    public ResponseEntity<ScheduleGetResponse> getone(
            @PathVariable Long scheduleId
    ){
        return  ResponseEntity.status(HttpStatus.OK).body(scheduleService.findOne(scheduleId));
    }

    @PutMapping("/schedules/{scheduleId}")
    public ResponseEntity<ScheduleUpdateResponse> getone(
            @PathVariable Long scheduleId
    ){
        return  ResponseEntity.status(HttpStatus.OK).body(scheduleService.findOne(scheduleId));
    }
}
