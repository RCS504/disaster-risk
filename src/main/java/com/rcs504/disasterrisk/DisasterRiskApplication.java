package com.rcs504.disasterrisk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DisasterRiskApplication {

    public static void main(String[] args) throws Exception {
        SpringApplication.run(DisasterRiskApplication.class, args);
        String feed=GdacsClient.fetchFeed();
        System.out.println(feed.length());
        System.out.println(feed.substring(0,500));
    }
}
