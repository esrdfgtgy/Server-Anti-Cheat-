package com.craftlabs.serveranticheat.core;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/** Conservative evidence aggregation; never turns one observation into an automatic punishment. */
public final class EvidenceScorer {
    private EvidenceScorer() {}

    public static List<DetectionDecision> evaluate(List<Evidence> observations, int minimumConfidence) {
        if (minimumConfidence < 1 || minimumConfidence > 100) {
            throw new IllegalArgumentException("minimumConfidence must be 1..100");
        }
        Map<CheckType, List<Evidence>> grouped = new EnumMap<>(CheckType.class);
        for (Evidence e : observations) grouped.computeIfAbsent(e.type(), ignored -> new ArrayList<>()).add(e);

        List<DetectionDecision> decisions = new ArrayList<>();
        grouped.forEach((type, items) -> {
            // Independent observations add confidence with diminishing returns.
            double remaining = 100.0;
            for (Evidence e : items) remaining *= (1.0 - e.weight() / 100.0);
            int score = (int) Math.round(100.0 - remaining);
            boolean independentSignals = items.size() >= 2;
            decisions.add(new DetectionDecision(type, score,
                    independentSignals && score >= minimumConfidence, items));
        });
        return List.copyOf(decisions);
    }
}
