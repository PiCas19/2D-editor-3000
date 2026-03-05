package ch.supsi.os.backend.config.application;

import ch.supsi.os.backend.service.api.IPreferenceService;
import com.google.inject.AbstractModule;
import org.mockito.Mockito;

public class PreferencesControllerTestModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(IPreferenceService.class).toInstance(Mockito.mock(IPreferenceService.class));
    }
}