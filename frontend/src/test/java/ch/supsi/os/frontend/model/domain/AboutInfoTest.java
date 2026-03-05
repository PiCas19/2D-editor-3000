package ch.supsi.os.frontend.model.domain;

import ch.supsi.os.frontend.model.impl.domain.AboutInfo;
import ch.supsi.os.frontend.model.impl.domain.Developer;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AboutInfoTest {

    @Test
    void testConstructorAndGetters() {
        List<Developer> developerList = new ArrayList<>();
        developerList.add(new Developer("Alice", "alice@example.com", "developer"));
        developerList.add(new Developer("Bob", "bob@example.com", "developer"));

        AboutInfo aboutInfo = new AboutInfo("1.0.0", "2025-01-01", developerList);

        assertEquals("1.0.0", aboutInfo.getVersion());
        assertEquals("2025-01-01", aboutInfo.getBuildDate());
        assertEquals(2, aboutInfo.getDevelopers().size());
        assertEquals("Alice", aboutInfo.getDevelopers().get(0).getName());
        assertEquals("bob@example.com", aboutInfo.getDevelopers().get(1).getEmail());
    }

    @Test
    void testDevelopersListIsUnmodifiable() {
        List<Developer> developerList = List.of(
                new Developer("Alice", "alice@example.com", "developer")
        );

        AboutInfo aboutInfo = new AboutInfo("2.0.0", "2025-12-31", developerList);
        List<Developer> unmodifiableDevelopers = aboutInfo.getDevelopers();

        assertThrows(UnsupportedOperationException.class, () -> {
            unmodifiableDevelopers.add(new Developer("Eve", "eve@example.com", "developer"));
        });
    }
}
