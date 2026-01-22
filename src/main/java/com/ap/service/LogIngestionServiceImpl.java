package com.ap.service;

import com.ap.entity.LogEntry;
import com.ap.repo.LogRepo;

public class LogIngestionServiceImpl implements LogIngestionService{
    private final LogRepo logRepo;

    public LogIngestionServiceImpl(LogRepo logRepo){
        this.logRepo = logRepo;
    }

    @Override
    public void ingest(LogEntry logEntry) {
        logRepo.save(logEntry);
    }
}
