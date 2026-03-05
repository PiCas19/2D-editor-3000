package ch.supsi.os.backend.config.repository;

import ch.supsi.os.backend.repository.api.IPreferenceRepository;
import ch.supsi.os.backend.repository.impl.FileSystemPreferenceRepository;
import com.google.inject.AbstractModule;

public class FileSystemPreferenceRepositoryTestModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(IPreferenceRepository.class).to(FileSystemPreferenceRepository.class);
    }
}