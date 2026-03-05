package ch.supsi.os.backend.config.service;

import ch.supsi.os.backend.repository.api.IPreferenceRepository;
import ch.supsi.os.backend.service.api.IPreferenceService;
import ch.supsi.os.backend.service.impl.PreferenceService;
import com.google.inject.AbstractModule;
import com.google.inject.Scopes;
import org.mockito.Mockito;

import java.util.Properties;

public class PreferenceServiceTestModule extends AbstractModule {
    @Override
    protected void configure() {
        IPreferenceRepository repositoryMock = Mockito.mock(IPreferenceRepository.class);
        Properties props = new Properties();
        props.setProperty("testKey", "testValue");
        Mockito.when(repositoryMock.getPreferences()).thenReturn(props);

        bind(IPreferenceRepository.class).toInstance(repositoryMock);
        bind(IPreferenceService.class).to(PreferenceService.class).in(Scopes.SINGLETON);
    }
}
