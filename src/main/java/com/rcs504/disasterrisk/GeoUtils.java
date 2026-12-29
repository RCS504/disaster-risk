package com.rcs504.disasterrisk;

public class GeoUtils {
    private static final double EARTH_RADIUS_KM = 6371.0;

    public static double distanceKm(double lat1, double lon1, double lat2, double lon2) {
        // Haversine formula
        double latitude1 = Math.toRadians(lat1);
        double latitude2 = Math.toRadians(lat2);
        double northSouth = Math.toRadians(lat2 - lat1);
        double eastWest = Math.toRadians(lon2 - lon1);

        double a = Math.sin(northSouth / 2) * Math.sin(northSouth / 2);
        double b = Math.sin(eastWest / 2) * Math.sin(eastWest / 2);
        b = b * Math.cos(latitude1) * Math.cos(latitude2);

        double mix = a + b;
        double angle = 2 * Math.atan2(Math.sqrt(mix), Math.sqrt(1 - mix));

        return EARTH_RADIUS_KM * angle;
    }
}
