package ch.supsi.os.backend.service.impl;

import ch.supsi.os.backend.config.service.SerializerServiceTestModule;
import ch.supsi.os.backend.service.api.ISerializerService;
import ch.supsi.os.backend.service.api.ISerializerVisitor;
import ch.supsi.os.backend.service.domain.AboutInfo;
import ch.supsi.os.backend.service.domain.Image;
import ch.supsi.os.backend.service.domain.RequestResponse;
import ch.supsi.os.backend.service.domain.wrapper.ResourceBundleAdapter;
import ch.supsi.os.backend.service.domain.wrapper.TransformationList;
import ch.supsi.os.backend.service.domain.wrapper.WriterList;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class SerializerServiceTest {

    @Inject
    private ISerializerService serializerService;

    @Inject
    private ISerializerVisitor visitorMock;
    private Image imageMock;
    private TransformationList transformationListMock;
    private WriterList writerListMock;
    private RequestResponse requestResponseMock;
    private AboutInfo aboutInfoMock;
    private ResourceBundleAdapter resourceBundleAdapterMock;

    @BeforeEach
    void setUp() {
        Injector injector = Guice.createInjector(new SerializerServiceTestModule());
        injector.injectMembers(this);
        imageMock = Mockito.mock(Image.class);
        transformationListMock = Mockito.mock(TransformationList.class);
        writerListMock = Mockito.mock(WriterList.class);
        requestResponseMock = Mockito.mock(RequestResponse.class);
        aboutInfoMock = Mockito.mock(AboutInfo.class);
        resourceBundleAdapterMock = Mockito.mock(ResourceBundleAdapter.class);

        when(imageMock.accept(visitorMock)).thenReturn("imageResult");
        when(transformationListMock.accept(visitorMock)).thenReturn("transformationListResult");
        when(writerListMock.accept(visitorMock)).thenReturn("writerListResult");
        when(requestResponseMock.accept(visitorMock)).thenReturn("requestResponseResult");
        when(aboutInfoMock.accept(visitorMock)).thenReturn("aboutInfoResult");
        when(resourceBundleAdapterMock.accept(visitorMock)).thenReturn("resourceBundleAdapterResult");
    }

    @Test
    void testSerializeImage() {
        assertEquals("imageResult", serializerService.serialize(imageMock));
    }

    @Test
    void testSerializeTransformationList() {
        assertEquals("transformationListResult", serializerService.serialize(transformationListMock));
    }

    @Test
    void testSerializeWriterList() {
        assertEquals("writerListResult", serializerService.serialize(writerListMock));
    }

    @Test
    void testSerializeRequestResponse() {
        assertEquals("requestResponseResult", serializerService.serialize(requestResponseMock));
    }

    @Test
    void testSerializeAboutInfo() {
        assertEquals("aboutInfoResult", serializerService.serialize(aboutInfoMock));
    }

    @Test
    void testSerializeResourceBundleAdapter() {
        assertEquals("resourceBundleAdapterResult", serializerService.serialize(resourceBundleAdapterMock));
    }
}
