package com.craftlabs.serveranticheat.core;

import java.util.List;

public record DetectionDecision(CheckType type, int confidence, boolean reportable, List<Evidence> evidence) {
    public DetectionDecision {
        evidence = List.copyOf(evidence);
    }
}
