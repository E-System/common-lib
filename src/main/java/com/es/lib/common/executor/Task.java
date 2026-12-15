package com.es.lib.common.executor;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.Duration;
import java.time.ZoneId;

@Getter
@RequiredArgsConstructor
public class Task {

    private final String id;
    private final Trigger trigger;
    private final Runnable task;

    static Task cron(String id, String cronExpr, ZoneId zone, Runnable task) {
        return new Task(
            id,
            new Trigger.Cron(cronExpr, zone),
            task
        );
    }

    static Task fixedDelay(String id, Duration duration, Duration initialDelay, Runnable task) {
        return new Task(
            id,
            new Trigger.Periodic(duration, initialDelay, false),
            task
        );
    }

    static Task fixedRate(String id, Duration period, Duration initialDelay, Runnable task) {
        return new Task(
            id,
            new Trigger.Periodic(period, initialDelay, true),
            task
        );
    }
}