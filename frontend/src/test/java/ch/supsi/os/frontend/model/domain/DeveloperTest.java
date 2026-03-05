package ch.supsi.os.frontend.model.domain;

import ch.supsi.os.frontend.model.impl.domain.Developer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DeveloperTest {

    @Test
    void testConstructorAndGetters() {
        Developer developer = new Developer("Alice", "alice@example.com", "developer");

        assertEquals("Alice", developer.getName());
        assertEquals("alice@example.com", developer.getEmail());
        assertEquals("developer", developer.getRole());
    }
}
