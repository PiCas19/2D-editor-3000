package ch.supsi.os.backend.config.service.domain.wrapper;

import ch.supsi.os.backend.service.api.ISerializerVisitor;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;

import java.util.ResourceBundle;

import static org.mockito.Mockito.mock;

public class ResourceBundleAdapterTestModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(ISerializerVisitor.class).toInstance(mock(ISerializerVisitor.class));
    }

    @Provides
    @Singleton
    ResourceBundle provideResourceBundle() {
        return mock(ResourceBundle.class);
    }
}
