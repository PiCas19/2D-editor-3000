package ch.supsi.os.backend.service.impl;

import ch.supsi.os.backend.config.service.AboutServiceTestModule;
import ch.supsi.os.backend.service.api.IAboutService;
import ch.supsi.os.backend.service.domain.AboutInfo;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AboutServiceTest {

    @Inject
    private IAboutService aboutService;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new AboutServiceTestModule());
        injector.injectMembers(this);
    }

    @Test
    void testGetAboutInfo() {
        AboutInfo aboutInfo = aboutService.getAboutInfo();
        assertNotNull(aboutInfo, "L'AboutInfo non dovrebbe essere null");
        assertEquals("1.0.0", aboutInfo.getVersion(), "La versione non corrisponde");
        assertEquals("2024-01-01", aboutInfo.getBuildDate(), "La data build non corrisponde");
        assertNotNull(aboutInfo.getDevelopers(), "La lista dei developer non dovrebbe essere null");
        assertFalse(aboutInfo.getDevelopers().isEmpty(), "La lista dei developer non dovrebbe essere vuota");
    }
}
