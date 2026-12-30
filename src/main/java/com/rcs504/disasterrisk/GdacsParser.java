package com.rcs504.disasterrisk;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

public class GdacsParser {
    public static List<Event> parse(String json) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode features = mapper.readTree(json).get("features");
        ArrayList<Event> events = new ArrayList<Event>();
        for (JsonNode feature : features) {
            JsonNode properties = feature.get("properties");
            JsonNode geometry = feature.get("geometry");
            long eventId = properties.get("eventid").asLong();
            int episodeId = properties.get("episodeid").asInt();
            String eventType = properties.get("eventtype").asString();
            String alertLevel = properties.get("alertlevel").asString();
            String name = properties.get("name").asString();
            String country = properties.get("country").asString();
            String dateModified = properties.get("datemodified").asString();
            String isCurrent = properties.get("iscurrent").asString();
            boolean current = "true".equals(isCurrent);
            double latitude = geometry.get("coordinates").get(1).asDouble();
            double longitude = geometry.get("coordinates").get(0).asDouble();
            events.add(new Event(eventId, episodeId, eventType, alertLevel, name,
                    country, latitude, longitude, current, dateModified));
        }
        return events;
    }
}
