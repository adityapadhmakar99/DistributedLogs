package com.ap.service;

import com.ap.constant.LogLevel;
import com.ap.entity.LogEntry;
import com.ap.entity.Service;
import com.ap.repo.LogRepo;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

public class LogQueryServiceImpl implements LogQueryService{
   private final LogRepo logRepo;

   public LogQueryServiceImpl(LogRepo logRepo){
       this.logRepo = logRepo;
   }

    @Override
    public List<LogEntry> query(Service service, LogLevel logLevel, Instant from, Instant to) {
        return logRepo.findAll()
                .stream()
                .filter(log -> log.getService().equals(service))
                .filter(log->log.getLogLevel() == logLevel)
                .filter(log->!log.getTimeStamp().isBefore(from)
                && !log.getTimeStamp().isAfter(to))
                .collect(Collectors.toList());
    }
}
