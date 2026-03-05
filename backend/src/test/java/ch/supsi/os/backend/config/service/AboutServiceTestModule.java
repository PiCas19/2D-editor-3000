package ch.supsi.os.backend.config.service;

import ch.supsi.os.backend.repository.api.IAboutRepository;
import ch.supsi.os.backend.service.api.IAboutService;
import ch.supsi.os.backend.service.api.ITranslationService;
import ch.supsi.os.backend.service.impl.AboutService;
import com.google.inject.AbstractModule;
import com.google.inject.Scopes;
import org.mockito.Mockito;

import java.util.Locale;
import java.util.ResourceBundle;

public class AboutServiceTestModule extends AbstractModule {

    @Override
    protected void configure() {
        IAboutRepository aboutRepositoryMock = Mockito.mock(IAboutRepository.class);
        ITranslationService translationServiceMock = Mockito.mock(ITranslationService.class);

        Mockito.when(aboutRepositoryMock.getNumberVersion()).thenReturn("1.0.0");
        Mockito.when(aboutRepositoryMock.getBuildDate("en")).thenReturn("2024-01-01");
        Mockito.when(aboutRepositoryMock.getDevelopers()).thenReturn(
                java.util.List.of(
                        new ch.supsi.os.backend.service.domain.Developer("John Doe", "john.doe@example.com", "Developer")
                )
        );

        ResourceBundle resourceBundleMock = Mockito.mock(ResourceBundle.class);
        Mockito.when(resourceBundleMock.getLocale()).thenReturn(Locale.ENGLISH);
        Mockito.when(translationServiceMock.getCurrentResourceBundle()).thenReturn(resourceBundleMock);

        bind(IAboutRepository.class).toInstance(aboutRepositoryMock);
        bind(ITranslationService.class).toInstance(translationServiceMock);

        bind(IAboutService.class).to(AboutService.class).in(Scopes.SINGLETON);
    }
}
