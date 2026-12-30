package com.rcs504.disasterrisk;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class GdacsParserTest {
    String json = """
                {"features":[
                  {"geometry":{"coordinates":[31.169, 8.351]},
                   "properties":{"eventid":1, "episodeid":2, "eventtype":"DR",
                                 "alertlevel":"Orange", "name":"Test drought",
                                 "country":"Sudan", "datemodified":"2026-12-30",
                                 "iscurrent":"true"}},
                   {"geometry":{"coordinates":[31.169, 8.351]},
                   "properties":{"eventid":2, "episodeid":2, "eventtype":"DR",
                                 "alertlevel":"Orange", "name":"Test drought",
                                 "country":"Sudan", "datemodified":"2026-12-30",
                                 "iscurrent":"false"}}
                ]}
            """;

    @Test
    void latitudeSecondCoordinate() throws Exception {
        List<Event> events = GdacsParser.parse(json);
        Event event = events.get(0);
        assertEquals(8.351, event.getLatitude(), 0.0001);
    }

    @Test
    void longitudeFirstCoordinate() throws Exception {
        List<Event> events = GdacsParser.parse(json);
        Event event = events.get(0);
        assertEquals(31.169, event.getLongitude(), 0.0001);
    }

    @Test
    void isCurrentTrue() throws Exception {
        List<Event> events = GdacsParser.parse(json);
        Event event = events.get(0);
        assertTrue(event.isCurrent());
    }

    @Test
    void isCurrentFalse() throws Exception {
        List<Event> events = GdacsParser.parse(json);
        Event event = events.get(1);
        assertFalse(event.isCurrent());
    }

    @Test
    void textFieldsCorrect() throws Exception {
        List<Event> events = GdacsParser.parse(json);
        Event event = events.get(0);
        assertEquals("DR", event.getEventType());
        assertEquals("Orange", event.getAlertLevel());
    }

    @Test
    void eventCount() throws Exception {
        List<Event> events = GdacsParser.parse(json);
        assertEquals(2, events.size());
    }


}
