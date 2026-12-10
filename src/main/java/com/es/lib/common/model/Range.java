package com.es.lib.common.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Range<T> {

    private T from;
    private T to;

    public static <T> Range<T> from(T from) {
        return of(from, null);
    }

    public static <T> Range<T> to(T to) {
        return of(null, to);
    }

    public static <T> Range<T> of(T from, T to) {
        return new Range<>(from, to);
    }

    public static <T> Range<T> empty() {
        return new Range<>();
    }

    public boolean isEmpty() {
        return from == null && to == null;
    }
}