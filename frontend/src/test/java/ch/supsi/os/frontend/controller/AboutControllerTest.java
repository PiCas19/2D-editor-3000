package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.api.IAboutModel;
import ch.supsi.os.frontend.model.impl.domain.AboutInfo;
import ch.supsi.os.frontend.view.api.IAboutView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class AboutControllerTest {

    private IAboutModel mockModel;
    private IAboutView mockView;
    private AboutController aboutController;

    @BeforeEach
    void setUp() {
        mockModel = Mockito.mock(IAboutModel.class);
        mockView = Mockito.mock(IAboutView.class);
        aboutController = new AboutController(mockModel, mockView);
    }

    @Test
    void testConstructor() {
        assertNotNull(aboutController);
    }

    @Test
    void testShowAbout() {
        AboutInfo mockAboutInfo = new AboutInfo("1.0.0", "2025-01-01", Collections.emptyList());
        when(mockModel.getAboutInfo()).thenReturn(mockAboutInfo);

        aboutController.showAbout();

        verify(mockModel).getAboutInfo();
        verify(mockView).showAbout(mockAboutInfo);
    }
}
