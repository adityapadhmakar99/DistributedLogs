package com.ap.repo;

import com.ap.entity.LogEntry;

import java.util.ArrayList;
import java.util.List;

public class InMemoryLogRepo implements LogRepo{
    private final List<LogEntry> logs = new ArrayList<>();

    @Override
    public void save(LogEntry logEntry) {
        logs.add(logEntry);
    }

    @Override
    public List<LogEntry> findAll() {
        return new ArrayList<>(logs);
    }
}
