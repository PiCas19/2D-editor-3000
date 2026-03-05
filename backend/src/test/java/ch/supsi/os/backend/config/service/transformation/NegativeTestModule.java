package ch.supsi.os.backend.config.service.transformation;

import ch.supsi.os.backend.service.impl.transformation.Negative;
import ch.supsi.os.backend.service.impl.transformation.Transformation;
import com.google.inject.AbstractModule;
import com.google.inject.Scopes;

public class NegativeTestModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(Transformation.class).to(Negative.class).in(Scopes.SINGLETON);
    }
}
