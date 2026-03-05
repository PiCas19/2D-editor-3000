package ch.supsi.os.backend.service.domain.wrapper;

import ch.supsi.os.backend.config.service.domain.wrapper.WriterListTestModule;
import ch.supsi.os.backend.service.api.ISerializerVisitor;
import ch.supsi.os.backend.service.domain.Writer;
import com.google.inject.Guice;
import com.google.inject.Injector;
import com.google.inject.Key;
import com.google.inject.TypeLiteral;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class WriterListTest {
    private Injector injector;
    private ISerializerVisitor visitor;
    private List<Writer> writers;

    @BeforeEach
    void setUp() {
        injector = Guice.createInjector(new WriterListTestModule());
        visitor = injector.getInstance(ISerializerVisitor.class);
        writers = injector.getInstance(Key.get(new TypeLiteral<List<Writer>>() {}));
    }

    @Test
    void testConstructorAndAccept() {
        WriterList writerList = new WriterList(writers);

        assertEquals(2, writerList.size());
        assertTrue(writerList.containsAll(writers));

        when(visitor.visit(writerList)).thenReturn("serialized");
        String result = writerList.accept(visitor);

        assertEquals("serialized", result);
        verify(visitor).visit(writerList);
    }

    @Test
    void testEmptyList() {
        List<Writer> emptyList = Arrays.asList();
        WriterList writerList = new WriterList(emptyList);

        assertTrue(writerList.isEmpty());

        when(visitor.visit(writerList)).thenReturn("");
        String result = writerList.accept(visitor);

        assertEquals("", result);
        verify(visitor).visit(writerList);
    }
}