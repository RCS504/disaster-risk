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
        System.out.println(events.size());
        int count = 0;
        for (Event event : events) {
            System.out.println(event);
            if (event.isCurrent()) {
                count++;
            }
        }
        System.out.println("Current events: " + count);
    }
}
