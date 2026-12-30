package com.rcs504.disasterrisk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class DisasterRiskApplication {

    public static void main(String[] args) throws Exception {
        SpringApplication.run(DisasterRiskApplication.class, args);

        String feed = GdacsClient.fetchFeed();
        List<Event> events = GdacsParser.parse(feed);
        Centre centre = new Centre("Sample Centre - Manila", 14.5995, 120.9842);

        double closestDistance = Double.MAX_VALUE;
        Event closestEvent = null;

        for (Event event : events) {
            double distance = GeoUtils.distanceKm(event.getLatitude(), event.getLongitude(),
                    centre.getLatitude(), centre.getLongitude());
            System.out.println(event.getName() + " is " +
                    Math.round(distance) + " km from " + centre.getName());

            if (closestDistance > distance) {
                closestDistance = distance;
                closestEvent = event;
            }
        }
        System.out.println();
        System.out.println("Closest: " + closestEvent + " (" + Math.round(closestDistance) + " km)");
        System.out.println("Total events " + events.size());
    }
}
