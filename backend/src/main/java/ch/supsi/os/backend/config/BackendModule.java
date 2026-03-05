package ch.supsi.os.backend.config;

import ch.supsi.os.backend.repository.api.*;
import ch.supsi.os.backend.repository.impl.*;
import ch.supsi.os.backend.repository.impl.reader.ChainHandler;
import ch.supsi.os.backend.repository.impl.writer.WriterContext;
import ch.supsi.os.backend.service.api.*;
import ch.supsi.os.backend.service.domain.Pipeline;
import ch.supsi.os.backend.service.impl.*;
import com.google.inject.AbstractModule;

/**
 * Guice module for configuring bindings in the backend layer.
 * <p>
 * This class defines the dependency injection configuration for the backend,
 * specifying bindings between interfaces and their concrete implementations.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class BackendModule extends AbstractModule {

    /**
     * Configures bindings for the backend.
     * <p>
     * Binds domain objects, services, and repositories to their concrete implementations.
     * </p>
     */
    @Override
    protected void configure() {
        // Domain
        bind(Pipeline.class);

        // Service Layer
        bind(IImageService.class).to(ImageService.class);
        bind(ISerializerService.class).to(SerializerService.class);
        bind(ITranslationService.class).to(TranslationServiceResourceBundle.class);
        bind(ISerializerVisitor.class).to(SerializerVisitorJSON.class);
        bind(IAboutService.class).to(AboutService.class);
        bind(ITransformationFactory.class).to(TransformationFactoryJSON.class);
        bind(IPreferenceService.class).to(PreferenceService.class);
        bind(IPipelineService.class).to(PipelineService.class);

        // Repository Layer
        bind(WriterContext.class);
        bind(IImageRepository.class).to(FileSystemImageRepository.class);
        bind(IAboutRepository.class).to(AboutRepository.class);
        bind(IPreferenceRepository.class).to(FileSystemPreferenceRepository.class);
        bind(IWriterFactory.class).to(WriterFactoryJSON.class);
        bind(ChainHandler.class);
        bind(IReaderRepository.class).to(ReaderRepositoryJSON.class);
        bind(ITranslationRepository.class).to(TranslationPropertiesRepository.class);
    }
}
