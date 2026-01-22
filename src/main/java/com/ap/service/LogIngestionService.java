package com.ap.service;

import com.ap.entity.LogEntry;

public interface LogIngestionService {
    void ingest(LogEntry logEntry);
}
