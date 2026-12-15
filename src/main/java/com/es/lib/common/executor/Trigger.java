package com.es.lib.common.executor;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

import java.time.Duration;
import java.time.ZoneId;

public interface Trigger {

    @Getter
    @ToString
    @RequiredArgsConstructor
    class Cron implements Trigger {

        private final String expression;
        private final ZoneId zoneId;
    }

    @Getter
    @RequiredArgsConstructor
    class Periodic implements Trigger {

        private final Duration period;
        private final Duration initialDelay;
        private final boolean fixedRate;

        public Periodic(Duration period) {
            this(period, null, false);
        }
    }

    class Cancel implements Trigger {}
}
