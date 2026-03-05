package ch.supsi.os.backend.config.repository;

import ch.supsi.os.backend.repository.api.ITranslationRepository;
import ch.supsi.os.backend.repository.impl.TranslationPropertiesRepository;
import com.google.inject.AbstractModule;

public class TranslationPropertiesRepositoryTestModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(ITranslationRepository.class).to(TranslationPropertiesRepository.class);
    }
}