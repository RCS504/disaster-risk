package com.rcs504.disasterrisk;

public class Event {
    private final long eventId;
    private final int episodeId;
    private final String eventType;
    private final String alertLevel;
    private final String name;
    private final String country;
    private final double latitude;
    private final double longitude;
    private final boolean current;
    private final String dateModified;

    public Event(long eventId, int episodeId, String eventType,
                 String alertLevel, String name, String country,
                 double latitude, double longitude, boolean current,
                 String dateModified) {
        this.eventId = eventId;
        this.episodeId = episodeId;
        this.eventType = eventType;
        this.alertLevel = alertLevel;
        this.name = name;
        this.country = country;
        this.latitude = latitude;
        this.longitude = longitude;
        this.current = current;
        this.dateModified = dateModified;
    }

    public long getEventId() {
        return eventId;
    }

    public int getEpisodeId() {
        return episodeId;
    }

    public String getEventType() {
        return eventType;
    }

    public String getAlertLevel() {
        return alertLevel;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public boolean isCurrent() {
        return current;
    }

    public String getDateModified() {
        return dateModified;
    }

    @Override
    public String toString() {
        return "[" + eventId + "] " + eventType + " " +
                alertLevel + " - " + country + " (" + latitude +
                ", " + longitude + ")";
    }


}
