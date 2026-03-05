package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.api.ITranslationModel;
import ch.supsi.os.frontend.view.api.IHistoryView;
import ch.supsi.os.frontend.view.api.IInfoBarView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

class HistoryControllerTest {

    private IHistoryView mockHistoryView;
    private IInfoBarView mockInfoBarView;
    private ITranslationModel mockTranslationModel;
    private HistoryController historyController;

    @BeforeEach
    void setUp() {
        mockHistoryView = Mockito.mock(IHistoryView.class);
        mockInfoBarView = Mockito.mock(IInfoBarView.class);
        mockTranslationModel = Mockito.mock(ITranslationModel.class);

        historyController = new HistoryController(mockHistoryView, mockInfoBarView, mockTranslationModel);
    }

    @Test
    void testConstructor() {
        assertNotNull(historyController, "HistoryController should be instantiated");
    }

    @Test
    void testClear() {
        String translatedMessage = "History cleared.";
        when(mockTranslationModel.translate("HistoryCleared")).thenReturn(translatedMessage);

        historyController.clear();

        verify(mockHistoryView, times(1)).clear();
        verify(mockTranslationModel, times(1)).translate("HistoryCleared");
        verify(mockInfoBarView, times(1)).update(translatedMessage);
    }
}
