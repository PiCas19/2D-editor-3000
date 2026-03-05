package ch.supsi.os.backend.config.service;

import ch.supsi.os.backend.repository.api.IImageRepository;
import com.google.inject.AbstractModule;
import org.mockito.Mockito;

public class ImageServiceTestModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(IImageRepository.class).toInstance(Mockito.mock(IImageRepository.class));
    }
}