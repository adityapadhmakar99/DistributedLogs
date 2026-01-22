package com.ap.service;

import com.ap.constant.LogLevel;
import com.ap.entity.LogEntry;
import com.ap.entity.Service;

import java.time.Instant;
import java.util.List;

public interface LogQueryService {
    List<LogEntry> query(Service service, LogLevel logLevel, Instant from, Instant to);
}
