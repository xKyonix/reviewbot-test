package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

final class StatsTest {

    @Test
    void maxOfSeveralValues() {
        assertEquals(7, Stats.max(new int[] { 3, 7, 5 }));
    }
}
