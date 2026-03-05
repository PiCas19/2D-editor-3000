package ch.supsi.os.backend.config.service.transformation;

import ch.supsi.os.backend.service.impl.transformation.RotateCounterClockwise;
import ch.supsi.os.backend.service.impl.transformation.Transformation;
import com.google.inject.AbstractModule;
import com.google.inject.Scopes;

public class RotateCounterClockwiseTestModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(Transformation.class).to(RotateCounterClockwise.class).in(Scopes.SINGLETON);
    }
}
