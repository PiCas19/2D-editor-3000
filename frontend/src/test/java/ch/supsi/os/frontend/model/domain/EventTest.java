package ch.supsi.os.frontend.model.domain;

import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.impl.domain.Event;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class EventTest {

    @Test
    void testSingleArgumentConstructor() {
        Event event = new Event("singleCommand");
        assertEquals("singleCommand", event.getName());
        assertNull(event.getArgs());
    }

    @Test
    void testTwoArgumentConstructor() {
        Event event = new Event("twoCommand", "testArgs");
        assertEquals("twoCommand", event.getName());
        assertEquals("testArgs", event.getArgs());
    }

    @Test
    void testImplementsIEvent() {
        IEvent event = new Event("command", "args");
        assertEquals("command", event.getName());
        assertEquals("args", event.getArgs());
    }
}
