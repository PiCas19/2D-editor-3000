package ch.supsi.os.backend.service.impl;

import ch.supsi.os.backend.config.service.PreferenceServiceTestModule;
import ch.supsi.os.backend.repository.api.IPreferenceRepository;
import ch.supsi.os.backend.service.api.IPreferenceService;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;

class PreferenceServiceTest {

    @Inject
    private IPreferenceService preferenceService;

    @Inject
    private IPreferenceRepository repositoryMock;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new PreferenceServiceTestModule());
        injector.injectMembers(this);
    }

    @Test
    void testSavePreference() {
        preferenceService.savePreference("someKey", "someValue");
        verify(repositoryMock).changeSetting("someKey", "someValue");
    }

    @Test
    void testGetPreference() {
        String value = preferenceService.getPreference("testKey");
        assertEquals("testValue", value);
    }
}
