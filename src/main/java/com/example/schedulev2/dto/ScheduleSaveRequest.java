package com.example.schedulev2.dto;

import lombok.Getter;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Getter
public class ScheduleSaveRequest {

    private String title;
    private String content;
    private String author;
    private String password;

    }
