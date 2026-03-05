package ch.supsi.os.frontend.model;

import ch.supsi.os.backend.application.AboutController;
import ch.supsi.os.frontend.model.impl.AboutModel;
import ch.supsi.os.frontend.model.impl.domain.AboutInfo;
import ch.supsi.os.frontend.model.impl.domain.Developer;
import ch.supsi.os.frontend.view.impl.DeserializerJSON;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AboutModelTest {

    private AboutModel aboutModel;
    private AboutController mockBackendController;
    private DeserializerJSON mockDeserializer;

    @BeforeEach
    void setUp() {
        mockBackendController = mock(AboutController.class);
        mockDeserializer = mock(DeserializerJSON.class);
    }

    @Test
    void testGetAboutInfoSuccess() throws JsonProcessingException {
        String aboutInfoJson = """
            {
                "version": "1.0.0",
                "buildDate": "2024-12-15",
                "developers": [
                    {"name": "Alice", "email": "alice@example.com", "role": "developer"},
                    {"name": "Bob", "email": "bob@example.com", "role": "developer"}
                ]
            }
        """;
        when(mockBackendController.getAboutInfo()).thenReturn(aboutInfoJson);

        List<Developer> developers = List.of(
                new Developer("Alice", "alice@example.com", "developer"),
                new Developer("Bob", "bob@example.com", "developer")
        );
        AboutInfo mockAboutInfo = new AboutInfo("1.0.0", "2024-12-15", developers);
        when(mockDeserializer.toAboutInfo(aboutInfoJson)).thenReturn(mockAboutInfo);

        aboutModel = new AboutModel(mockBackendController, mockDeserializer);

        AboutInfo aboutInfo = aboutModel.getAboutInfo();
        assertNotNull(aboutInfo);
        assertEquals("1.0.0", aboutInfo.getVersion());
        assertEquals("2024-12-15", aboutInfo.getBuildDate());
        assertEquals(2, aboutInfo.getDevelopers().size());
        assertEquals("Alice", aboutInfo.getDevelopers().get(0).getName());
    }

    @Test
    void testGetAboutInfoHandlesJsonProcessingException() throws JsonProcessingException {
        when(mockBackendController.getAboutInfo()).thenReturn("invalid_json");
        when(mockDeserializer.toAboutInfo(anyString()))
                .thenThrow(new JsonProcessingException("Mock exception") {});

        AboutModel aboutModel = assertDoesNotThrow(() -> new AboutModel(mockBackendController, mockDeserializer));
        AboutInfo aboutInfo = aboutModel.getAboutInfo();

        assertNotNull(aboutInfo);
        assertEquals("", aboutInfo.getVersion());
        assertEquals("", aboutInfo.getBuildDate());
        assertTrue(aboutInfo.getDevelopers().isEmpty());
    }





    @Test
    void testGetAboutInfoWithEmptyDevelopers() throws JsonProcessingException {
        String aboutInfoJson = """
            {
                "version": "1.0.0",
                "buildDate": "2024-12-15",
                "developers": []
            }
        """;
        when(mockBackendController.getAboutInfo()).thenReturn(aboutInfoJson);

        AboutInfo mockAboutInfo = new AboutInfo("1.0.0", "2024-12-15", Collections.emptyList());
        when(mockDeserializer.toAboutInfo(aboutInfoJson)).thenReturn(mockAboutInfo);

        aboutModel = new AboutModel(mockBackendController, mockDeserializer);

        AboutInfo aboutInfo = aboutModel.getAboutInfo();
        assertNotNull(aboutInfo);
        assertEquals("1.0.0", aboutInfo.getVersion());
        assertEquals("2024-12-15", aboutInfo.getBuildDate());
        assertTrue(aboutInfo.getDevelopers().isEmpty());
    }
}
