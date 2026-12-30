package com.rcs504.disasterrisk;

public class Centre {
    private final String name;
    private final double latitude;
    private final double longitude;

    public Centre(String name, double latitude, double longitude) {
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getName() {
        return name;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    @Override
    public String toString() {
        return name+" ("+latitude+", "+longitude+")";
    }
}
