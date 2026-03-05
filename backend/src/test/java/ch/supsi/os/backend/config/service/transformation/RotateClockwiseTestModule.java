package ch.supsi.os.backend.config.service.transformation;

import ch.supsi.os.backend.service.impl.transformation.RotateClockwise;
import ch.supsi.os.backend.service.impl.transformation.Transformation;
import com.google.inject.AbstractModule;
import com.google.inject.Scopes;

public class RotateClockwiseTestModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(Transformation.class).to(RotateClockwise.class).in(Scopes.SINGLETON);
    }
}
