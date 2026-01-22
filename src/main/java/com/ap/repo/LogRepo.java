package com.ap.repo;

import com.ap.entity.LogEntry;

import java.util.List;

public interface LogRepo {
    void save(LogEntry logEntry);
    List<LogEntry> findAll();
}
