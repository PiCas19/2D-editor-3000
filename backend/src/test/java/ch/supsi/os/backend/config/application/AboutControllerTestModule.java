package ch.supsi.os.backend.config.application;

import ch.supsi.os.backend.service.api.IAboutService;
import ch.supsi.os.backend.service.api.ISerializerService;
import com.google.inject.AbstractModule;
import org.mockito.Mockito;

public class AboutControllerTestModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(IAboutService.class).toInstance(Mockito.mock(IAboutService.class));
        bind(ISerializerService.class).toInstance(Mockito.mock(ISerializerService.class));
    }
}
