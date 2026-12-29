package com.rcs504.disasterrisk;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GeoUtilsTest {
    @Test
    void belfastDublinDistanceKm() {
        double result = GeoUtils.distanceKm(54.597, -5.930, 53.350, -6.260);
        assertEquals(140, result, 1);
    }

    @Test
    void swappedOrderGivesSameDistance() {
        double forward = GeoUtils.distanceKm(54.597, -5.930, 53.350, -6.260);
        double backward = GeoUtils.distanceKm(53.350, -6.260, 54.597, -5.930);
        assertEquals(forward, backward, 0.00000001);
    }

    @Test
    void samePointDistanceIsZero() {
        double result = GeoUtils.distanceKm(54.597, -5.930, 54.597, -5.930);
        assertEquals(0, result, 0.0000001);
    }
}
