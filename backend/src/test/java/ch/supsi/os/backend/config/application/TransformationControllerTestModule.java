package ch.supsi.os.backend.config.application;

import ch.supsi.os.backend.repository.api.ITransformationFactory;
import ch.supsi.os.backend.service.api.ISerializerService;
import com.google.inject.AbstractModule;
import org.mockito.Mockito;

public class TransformationControllerTestModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(ITransformationFactory.class).toInstance(Mockito.mock(ITransformationFactory.class));
        bind(ISerializerService.class).toInstance(Mockito.mock(ISerializerService.class));
    }
}
