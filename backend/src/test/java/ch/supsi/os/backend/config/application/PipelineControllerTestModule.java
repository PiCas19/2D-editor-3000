package ch.supsi.os.backend.config.application;

import ch.supsi.os.backend.service.api.IImageService;
import ch.supsi.os.backend.service.api.IPipelineService;
import ch.supsi.os.backend.service.api.ISerializerService;
import ch.supsi.os.backend.service.api.ITranslationService;
import com.google.inject.AbstractModule;

import static org.mockito.Mockito.mock;

public class PipelineControllerTestModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(IPipelineService.class).toInstance(mock(IPipelineService.class));
        bind(ISerializerService.class).toInstance(mock(ISerializerService.class));
        bind(IImageService.class).toInstance(mock(IImageService.class));
        bind(ITranslationService.class).toInstance(mock(ITranslationService.class));
    }
}