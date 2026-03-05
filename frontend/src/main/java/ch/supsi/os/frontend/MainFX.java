package ch.supsi.os.frontend;

import ch.supsi.os.backend.config.BackendModule;
import ch.supsi.os.frontend.config.FrontendModule;
import ch.supsi.os.frontend.config.GuiceFxmlLoader;
import ch.supsi.os.frontend.controller.PreferencesController;
import ch.supsi.os.frontend.controller.TranslationController;
import ch.supsi.os.frontend.model.impl.TransformationModel;
import com.google.inject.Guice;
import com.google.inject.Injector;
import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.ResourceBundle;

/**
 * The {@code MainFX} class is the main entry point for the JavaFX application.
 *
 * <p>This class is responsible for setting up the dependency injection framework using Google Guice,
 * initializing the application preferences, loading the main view, and launching the JavaFX application.</p>
 *
 * <p><b>Responsibilities:</b></p>
 * <ul>
 *   <li>Initialize the dependency injection modules for backend and frontend.</li>
 *   <li>Load and display the main JavaFX view.</li>
 *   <li>Set up application-wide preferences and translations.</li>
 * </ul>
 *
 * @see Application
 * @see Guice
 * @see GuiceFxmlLoader
 * @see PreferencesController
 * @see TranslationController
 * @see TransformationModel
 *
 * @author Luca Del Curto
 * @author Pierpaolo Casati
 * @author Mattia Christen
 */
public class MainFX extends Application {

    private static Injector injector;

    /**
     * Initializes the application by setting up the Google Guice injector with the required modules.
     */
    @Override
    public void init() {
        injector = Guice.createInjector(
                new BackendModule(),
                new FrontendModule()
        );
    }

    /**
     * Allows for setting a custom injector for dependency injection, useful for testing or modular configurations.
     *
     * @param injector the custom {@link Injector} to use for dependency injection
     */
    public void setInjector(Injector injector) {
        MainFX.injector = injector;
    }

    /**
     * Starts the JavaFX application by loading the main view and initializing necessary components.
     *
     * @param primaryStage the primary stage for the application
     * @throws Exception if an error occurs during application startup
     */
    @Override
    public void start(Stage primaryStage) throws Exception {
        // Load application preferences
        injector.getInstance(PreferencesController.class).loadPreferences();

        // Get the current translations
        ResourceBundle bundle = injector.getInstance(TranslationController.class).getCurrentResourceBundle();

        // Load the main FXML view
        GuiceFxmlLoader fxmlLoader = injector.getInstance(GuiceFxmlLoader.class);
        Parent root = fxmlLoader.load("/view/MainView.fxml", bundle);

        // Load the transformation list
        injector.getInstance(TransformationModel.class).loadTransformationList();

        // Set up the main scene
        Scene scene = new Scene(root);
        primaryStage.setMinWidth(1200);
        primaryStage.setMinHeight(800);
        primaryStage.setTitle("2D Editor 3000");
        primaryStage.setScene(scene);

        // Show the main stage
        primaryStage.show();
    }

    /**
     * The main method serves as the entry point for the application. It launches the JavaFX application.
     *
     * @param args the command-line arguments passed to the application
     */
    public static void main(String[] args) {
        launch(args);
    }
}
