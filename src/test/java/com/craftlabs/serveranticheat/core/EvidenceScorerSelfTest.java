package com.craftlabs.serveranticheat.core;

import java.time.Instant;
import java.util.List;

/** Dependency-free smoke tests for the pure Java evidence engine. Run with the documented command. */
public final class EvidenceScorerSelfTest {
    public static void main(String[] args) {
        Evidence one = new Evidence(CheckType.FLY, 95, "single observation", Instant.EPOCH);
        var oneResult = EvidenceScorer.evaluate(List.of(one), 85).getFirst();
        require(!oneResult.reportable(), "one observation must never be reportable");

        Evidence a = new Evidence(CheckType.FLY, 75, "signal A", Instant.EPOCH);
        Evidence b = new Evidence(CheckType.FLY, 70, "signal B", Instant.EPOCH.plusSeconds(1));
        var combined = EvidenceScorer.evaluate(List.of(a, b), 85).getFirst();
        require(combined.reportable(), "two strong independent signals should pass configured threshold");
        require(combined.confidence() >= 85, "combined confidence should meet threshold");

        var unrelated = EvidenceScorer.evaluate(List.of(a,
                new Evidence(CheckType.SPEED, 70, "different category", Instant.EPOCH)), 85);
        require(unrelated.size() == 2, "different check categories must not be combined");
        System.out.println("EvidenceScorerSelfTest: PASS");
    }

    private static void require(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
