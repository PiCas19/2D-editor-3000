package ch.supsi.os.backend.config.application;

import ch.supsi.os.backend.service.api.ISerializerService;
import ch.supsi.os.backend.service.api.ITranslationService;
import com.google.inject.AbstractModule;
import org.mockito.Mockito;

public class TranslationControllerTestModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(ITranslationService.class).toInstance(Mockito.mock(ITranslationService.class));
        bind(ISerializerService.class).toInstance(Mockito.mock(ISerializerService.class));
    }
}