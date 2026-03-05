package ch.supsi.os.frontend.model;

import ch.supsi.os.backend.application.PersistenceController;
import ch.supsi.os.frontend.model.impl.PersistenceModel;
import ch.supsi.os.frontend.model.impl.domain.Writer;
import ch.supsi.os.frontend.view.api.IDeserializer;
import com.fasterxml.jackson.core.JsonProcessingException;
import javafx.stage.FileChooser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PersistenceModelTest {
    private PersistenceController mockBackendController;
    private IDeserializer mockDeserializer;
    private PersistenceModel persistenceModel;

    @TempDir
    Path tempDir;

    @BeforeEach
    void setUp() throws Exception {
        mockBackendController = mock(PersistenceController.class);
        mockDeserializer = mock(IDeserializer.class);

        String mockWriterData = "mockWritersData";
        when(mockBackendController.getAvailableWriters()).thenReturn(mockWriterData);
        when(mockDeserializer.toWriterList(mockWriterData)).thenReturn(List.of(
                new Writer("ppm", "Portable Pixmap (PPM)"),
                new Writer("pbm", "Portable Bitmap (PBM)"),
                new Writer("pgm", "Portable Graymap (PGM)")
        ));

        persistenceModel = new PersistenceModel(mockBackendController, mockDeserializer);
    }

    @Test
    void testEnsureFileExtensionReflection() throws Exception {
        Method ensureFileExtensionMethod = PersistenceModel.class.getDeclaredMethod("ensureFileExtension", File.class, String.class);
        ensureFileExtensionMethod.setAccessible(true);

        File fileWithoutExtension = tempDir.resolve("testFile").toFile();
        File fileWithExtension = tempDir.resolve("testFile.pgm").toFile();

        File resultWithExtension = (File) ensureFileExtensionMethod.invoke(persistenceModel, fileWithExtension, "pgm");
        File resultWithoutExtension = (File) ensureFileExtensionMethod.invoke(persistenceModel, fileWithoutExtension, "pgm");

        assertEquals(fileWithExtension.getAbsolutePath(), resultWithExtension.getAbsolutePath());
        assertEquals(fileWithoutExtension.getAbsolutePath() + ".pgm", resultWithoutExtension.getAbsolutePath());
    }

    @Test
    void testGetSelectedFormatReflection() throws Exception {
        FileChooser mockFileChooser = mock(FileChooser.class);
        when(mockFileChooser.getSelectedExtensionFilter())
                .thenReturn(new FileChooser.ExtensionFilter("Portable Pixmap (PPM)", "*.ppm"));

        Method getSelectedFormatMethod = PersistenceModel.class.getDeclaredMethod("getSelectedFormat", FileChooser.class);
        getSelectedFormatMethod.setAccessible(true);

        String selectedFormat = (String) getSelectedFormatMethod.invoke(persistenceModel, mockFileChooser);

        assertEquals("ppm", selectedFormat);
    }

    @Test
    void testGetSelectedFormatThrowsException() throws Exception {
        FileChooser mockFileChooser = mock(FileChooser.class);
        when(mockFileChooser.getSelectedExtensionFilter())
                .thenReturn(new FileChooser.ExtensionFilter("Unknown Format", "*.xyz"));

        Method getSelectedFormatMethod = PersistenceModel.class.getDeclaredMethod("getSelectedFormat", FileChooser.class);
        getSelectedFormatMethod.setAccessible(true);

        try {
            getSelectedFormatMethod.invoke(persistenceModel, mockFileChooser);
            fail("Expected IllegalArgumentException was not thrown");
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            assertTrue(cause instanceof IllegalArgumentException);
            assertEquals("Unknown format selected", cause.getMessage());
        }
    }


    @Test
    void testSave() {
        when(mockBackendController.save()).thenReturn("Save successful");

        String result = persistenceModel.save();

        assertEquals("Save successful", result);
        verify(mockBackendController).save();
    }

    @Test
    void testSaveAsRefactored() throws Exception {
        //TODO: save as test
    }




    @Test
    void testConstructorHandlesJsonProcessingException() throws Exception {
        when(mockBackendController.getAvailableWriters()).thenReturn("mockWriterData");
        when(mockDeserializer.toWriterList(anyString())).thenThrow(new JsonProcessingException("Mock exception") {});

        PersistenceModel model = new PersistenceModel(mockBackendController, mockDeserializer);

        Field availableWritersField = PersistenceModel.class.getDeclaredField("availableWriters");
        availableWritersField.setAccessible(true);
        List<?> availableWriters = (List<?>) availableWritersField.get(model);

        assertNotNull(model);
        assertNotNull(availableWriters);
        assertTrue(availableWriters.isEmpty());
    }
}
