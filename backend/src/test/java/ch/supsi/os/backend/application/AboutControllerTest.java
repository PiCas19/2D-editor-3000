package ch.supsi.os.backend.application;


import ch.supsi.os.backend.config.application.AboutControllerTestModule;
import ch.supsi.os.backend.service.api.IAboutService;
import ch.supsi.os.backend.service.api.ISerializerService;
import ch.supsi.os.backend.service.domain.AboutInfo;
import ch.supsi.os.backend.service.domain.Developer;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AboutControllerTest {
    @Inject
    private IAboutService mockAboutService;

    @Inject
    private ISerializerService mockSerializerService;

    private AboutController aboutController;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new AboutControllerTestModule());
        injector.injectMembers(this);
        aboutController = injector.getInstance(AboutController.class);
    }

    @Test
    void testGetAboutInfo() {
        List<Developer> developers = Arrays.asList(
                new Developer("Test Dev", "test@example.com", "Developer")
        );
        AboutInfo mockAboutInfo = new AboutInfo("1.0.0", "2024-01-01", developers);
        String expectedSerializedInfo = "{\"version\":\"1.0.0\",\"buildDate\":\"2024-01-01\"}";

        when(mockAboutService.getAboutInfo()).thenReturn(mockAboutInfo);
        when(mockSerializerService.serialize(mockAboutInfo)).thenReturn(expectedSerializedInfo);

        String result = aboutController.getAboutInfo();

        assertNotNull(result);
        assertEquals(expectedSerializedInfo, result);

        verify(mockAboutService, times(1)).getAboutInfo();
        verify(mockSerializerService, times(1)).serialize(mockAboutInfo);
    }

    @Test
    void testGetAboutInfoWithEmptyDevelopers() {
        AboutInfo mockAboutInfo = new AboutInfo("1.0.0", "2024-01-01", List.of());
        String expectedSerializedInfo = "{\"version\":\"1.0.0\",\"buildDate\":\"2024-01-01\",\"developers\":[]}";

        when(mockAboutService.getAboutInfo()).thenReturn(mockAboutInfo);
        when(mockSerializerService.serialize(mockAboutInfo)).thenReturn(expectedSerializedInfo);

        String result = aboutController.getAboutInfo();

        assertNotNull(result);
        assertEquals(expectedSerializedInfo, result);
        verify(mockAboutService).getAboutInfo();
        verify(mockSerializerService).serialize(mockAboutInfo);
    }

    @Test
    void testGetAboutInfoWhenSerializationFails() {
        AboutInfo mockAboutInfo = new AboutInfo("1.0.0", "2024-01-01", List.of());

        when(mockAboutService.getAboutInfo()).thenReturn(mockAboutInfo);
        when(mockSerializerService.serialize(mockAboutInfo)).thenThrow(new RuntimeException("Serialization failed"));

        assertThrows(RuntimeException.class, () -> aboutController.getAboutInfo());

        verify(mockAboutService).getAboutInfo();
        verify(mockSerializerService).serialize(mockAboutInfo);
    }
}