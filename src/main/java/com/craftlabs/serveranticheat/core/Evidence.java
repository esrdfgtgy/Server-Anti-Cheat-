package com.craftlabs.serveranticheat.core;

import java.time.Instant;
import java.util.Objects;

/** A single observation. It is not, by itself, proof of cheating. */
public record Evidence(CheckType type, int weight, String detail, Instant observedAt) {
    public Evidence {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(detail, "detail");
        Objects.requireNonNull(observedAt, "observedAt");
        if (weight < 0 || weight > 100) throw new IllegalArgumentException("weight must be 0..100");
        if (detail.length() > 500) throw new IllegalArgumentException("detail too long");
    }
}
