package ch.supsi.os.backend.config.service;

import ch.supsi.os.backend.repository.api.ITransformationFactory;
import ch.supsi.os.backend.service.api.IPipelineService;
import ch.supsi.os.backend.service.domain.Pipeline;
import ch.supsi.os.backend.service.impl.PipelineService;
import com.google.inject.AbstractModule;
import com.google.inject.Scopes;
import org.mockito.Mockito;

public class PipelineServiceTestModule extends AbstractModule {

    @Override
    protected void configure() {
        ITransformationFactory factoryMock = Mockito.mock(ITransformationFactory.class);

        bind(ITransformationFactory.class).toInstance(factoryMock);

        Pipeline pipeline = new Pipeline(factoryMock);
        bind(Pipeline.class).toInstance(pipeline);

        bind(IPipelineService.class).to(PipelineService.class).in(Scopes.SINGLETON);
    }
}
