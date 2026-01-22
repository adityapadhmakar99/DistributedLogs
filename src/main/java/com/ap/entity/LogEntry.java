package com.ap.entity;

import com.ap.constant.LogLevel;
import lombok.Getter;

import java.time.Instant;

@Getter
public class LogEntry {
    private String message;
    private LogLevel logLevel;
    private Service service;
    private Instant timeStamp;

    public LogEntry(String message, LogLevel logLevel, Service service){
        this.message = message;
        this.logLevel = logLevel;
        this.service = service;
        timeStamp = Instant.now();
    }
}
