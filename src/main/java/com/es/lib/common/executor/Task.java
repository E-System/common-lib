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

    public boolean isCancel() {
        return trigger instanceof Trigger.Cancel;
    }

    public static Task cron(String id, String cronExpr, ZoneId zone, Runnable task) {
        return new Task(
            id,
            new Trigger.Cron(cronExpr, zone),
            task
        );
    }

    public static Task fixedDelay(String id, Duration duration, Runnable task) {
        return fixedDelay(id, duration, Duration.ZERO, task);
    }

    public static Task fixedDelay(String id, Duration duration, Duration initialDelay, Runnable task) {
        return new Task(
            id,
            new Trigger.Periodic(duration, initialDelay, false),
            task
        );
    }

    public static Task fixedRate(String id, Duration period, Runnable task) {
        return fixedRate(id, period, Duration.ZERO, task);
    }

    public static Task fixedRate(String id, Duration period, Duration initialDelay, Runnable task) {
        return new Task(
            id,
            new Trigger.Periodic(period, initialDelay, true),
            task
        );
    }

    public static Task cancel(String id) {
        return new Task(
            id,
            new Trigger.Cancel(),
            null
        );
    }
}