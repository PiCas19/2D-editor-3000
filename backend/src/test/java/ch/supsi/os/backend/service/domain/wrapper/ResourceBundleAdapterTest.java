package ch.supsi.os.backend.service.domain.wrapper;

import ch.supsi.os.backend.config.service.domain.wrapper.ResourceBundleAdapterTestModule;
import ch.supsi.os.backend.service.api.ISerializerVisitor;
import com.google.inject.Guice;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ResourceBundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ResourceBundleAdapterTest {
    private Injector injector;
    private ISerializerVisitor visitor;
    private ResourceBundle bundle;

    @BeforeEach
    void setUp() {
        injector = Guice.createInjector(new ResourceBundleAdapterTestModule());
        visitor = injector.getInstance(ISerializerVisitor.class);
        bundle = injector.getInstance(ResourceBundle.class);
    }

    @Test
    void testAccept() {
        ResourceBundleAdapter adapter = new ResourceBundleAdapter(bundle);
        when(visitor.visit(bundle)).thenReturn("serialized");

        String result = adapter.accept(visitor);

        assertEquals("serialized", result);
        verify(visitor).visit(bundle);
    }
}