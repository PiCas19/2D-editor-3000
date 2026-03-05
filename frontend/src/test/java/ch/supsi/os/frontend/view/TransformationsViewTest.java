package ch.supsi.os.frontend.view;

import ch.supsi.os.frontend.controller.TranslationController;
import ch.supsi.os.frontend.model.api.IEventDispatcher;
import ch.supsi.os.frontend.model.api.ITransformationModel;
import ch.supsi.os.frontend.model.impl.domain.Transformation;
import ch.supsi.os.frontend.view.impl.TransformationsView;
import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

public class TransformationsViewTest {

    private TransformationsView transformationsView;
    private TranslationController mockTranslationController;
    private IEventDispatcher mockEventDispatcher;
    private ITransformationModel mockTransformationModel;

    private TextField searchField;
    private VBox transformationsContainer;
    private ToggleButton showAllBtn;
    private ToggleButton showTransformationsBtn;
    private ToggleButton showColorFiltersBtn;

    @BeforeAll
    static void initJFX() {
        new JFXPanel(); // Initialize JavaFX Toolkit
    }

    @BeforeEach
    void setUp() throws Exception {
        mockTranslationController = mock(TranslationController.class);
        mockEventDispatcher = mock(IEventDispatcher.class);
        mockTransformationModel = mock(ITransformationModel.class);

        transformationsView = new TransformationsView(mockTranslationController, mockEventDispatcher, mockTransformationModel);

        searchField = new TextField();
        transformationsContainer = new VBox();
        showAllBtn = new ToggleButton();
        showTransformationsBtn = new ToggleButton();
        showColorFiltersBtn = new ToggleButton();

        initializeField("searchField", searchField);
        initializeField("transformationsContainer", transformationsContainer);
        initializeField("showAllBtn", showAllBtn);
        initializeField("showTransformationsBtn", showTransformationsBtn);
        initializeField("showColorFiltersBtn", showColorFiltersBtn);

        Platform.runLater(transformationsView::initialize);
    }

    private void initializeField(String fieldName, Object value) throws Exception {
        Field field = TransformationsView.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        field.set(transformationsView, value);
    }

    private List<Transformation> getSampleTransformations() {
        return Arrays.asList(
                new Transformation("rotate_clockwise", "GEOMETRIC"),
                new Transformation("rotate_counterclockwise", "GEOMETRIC"),
                new Transformation("flip_horizontal", "GEOMETRIC"),
                new Transformation("flip_vertical", "GEOMETRIC"),
                new Transformation("negative", "COLOR_FILTER")
        );
    }

    @Test
    void testOnTransformationsUpdate() {
        Platform.runLater(() -> {
            List<Transformation> transformations = getSampleTransformations();
            transformationsView.onTransformationsUpdate(transformations);
            assertEquals(5, transformationsContainer.getChildren().size());
        });
        waitForFX();
    }

    @Test
    void testFilterAndDisplayTransformations_AllSelected() {
        Platform.runLater(() -> {
            List<Transformation> transformations = getSampleTransformations();
            transformationsView.onTransformationsUpdate(transformations);
            showAllBtn.setSelected(true);
            transformationsView.handleShowAllTransformations();
            assertEquals(5, transformationsContainer.getChildren().size());
        });
        waitForFX();
    }

    @Test
    void testFilterAndDisplayTransformations_GeometricSelected() {
        Platform.runLater(() -> {
            List<Transformation> transformations = getSampleTransformations();
            transformationsView.onTransformationsUpdate(transformations);
            showTransformationsBtn.setSelected(true);
            transformationsView.handleShowGeometricTransformations();
            assertEquals(4, transformationsContainer.getChildren().size());
        });
        waitForFX();
    }

    @Test
    void testFilterAndDisplayTransformations_ColorFilterSelected() {
        Platform.runLater(() -> {
            List<Transformation> transformations = getSampleTransformations();
            transformationsView.onTransformationsUpdate(transformations);
            showColorFiltersBtn.setSelected(true);
            transformationsView.handleShowColorFilters();
            assertEquals(1, transformationsContainer.getChildren().size());
        });
        waitForFX();
    }

    @Test
    void testSearchTransformations() {
        Platform.runLater(() -> {
            List<Transformation> transformations = getSampleTransformations();
            when(mockTranslationController.translate(anyString())).thenAnswer(invocation -> invocation.getArgument(0));
            transformationsView.onTransformationsUpdate(transformations);
            searchField.setText("rotate");
            transformationsView.filterAndDisplayTransformations();
            assertEquals(2, transformationsContainer.getChildren().size());
        });
        waitForFX();
    }

    @Test
    void testNoTransformations() {
        Platform.runLater(() -> {
            transformationsView.onTransformationsUpdate(Collections.emptyList());
            assertEquals(1, transformationsContainer.getChildren().size());
            assertTrue(transformationsContainer.getChildren().get(0) instanceof Label);
        });
        waitForFX();
    }

    @Test
    void testCreateTransformationCardEvent() {
        Platform.runLater(() -> {
            when(mockTranslationController.translate(anyString())).thenAnswer(invocation -> invocation.getArgument(0));
            HBox card = transformationsView.createTransformationCard("rotate_clockwise");
            assertNotNull(card);
            assertEquals(3, card.getChildren().size());
            Button addButton = (Button) card.getChildren().get(2);
            addButton.fire();
            verify(mockEventDispatcher, times(1)).dispatchEvent(argThat(event -> event.getName().equals("rotate_clockwise")));
        });
        waitForFX();
    }

    private void waitForFX() {
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
