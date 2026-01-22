package com.ap;

import com.ap.constant.LogLevel;
import com.ap.entity.LogEntry;
import com.ap.entity.Service;
import com.ap.repo.InMemoryLogRepo;
import com.ap.service.LogIngestionService;
import com.ap.service.LogIngestionServiceImpl;
import com.ap.service.LogQueryService;
import com.ap.service.LogQueryServiceImpl;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class Main {
    public static void main(String[] args) {
        InMemoryLogRepo inMemoryLogRepo = new InMemoryLogRepo();
        LogIngestionService logIngestionService = new LogIngestionServiceImpl(inMemoryLogRepo);
        LogQueryService logQueryService = new LogQueryServiceImpl(inMemoryLogRepo);

        Service orderService = new Service("Order-Service");

        logIngestionService.ingest(
                new LogEntry("Order Created", LogLevel.INFO, orderService)
        );

        logIngestionService.ingest(
                new LogEntry("Payment Failed", LogLevel.ERROR, orderService)
        );

        Instant now = Instant.now();

        logQueryService.query(
                orderService,
                LogLevel.ERROR,
                now.minus(5, ChronoUnit.MINUTES),
                now
        ).forEach(log -> System.out.println(log.getMessage()));
    }
}