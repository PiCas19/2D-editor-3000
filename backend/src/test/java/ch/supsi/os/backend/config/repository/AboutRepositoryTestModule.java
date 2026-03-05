package ch.supsi.os.backend.config.repository;

import ch.supsi.os.backend.repository.api.IAboutRepository;
import ch.supsi.os.backend.repository.impl.AboutRepository;
import com.google.inject.AbstractModule;
import com.google.inject.Scopes;

public class AboutRepositoryTestModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(IAboutRepository.class).to(AboutRepository.class).in(Scopes.SINGLETON);
    }
}
