package ch.supsi.os.frontend.config;

import com.google.inject.Inject;
import com.google.inject.Injector;
import javafx.fxml.FXMLLoader;

import java.io.IOException;
import java.util.ResourceBundle;

/**
 * The {@code GuiceFxmlLoader} class integrates Google Guice with JavaFX's {@link FXMLLoader}.
 * It allows FXML files to use Guice for dependency injection, simplifying controller management
 * and enabling seamless integration with the application configuration.
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public class GuiceFxmlLoader {

    private final Injector injector;

    /**
     * Constructs a new {@code GuiceFxmlLoader} with the specified Guice injector.
     *
     * @param injector the Guice {@link Injector} used to provide dependencies for FXML controllers.
     */
    @Inject
    public GuiceFxmlLoader(Injector injector) {
        this.injector = injector;
    }

    /**
     * Loads an FXML file and initializes its controller using Guice for dependency injection.
     *
     * @param fxmlPath the path to the FXML file to be loaded.
     * @param bundle   the {@link ResourceBundle} used for localization in the FXML file.
     * @param <T>      the type of the root element defined in the FXML file.
     * @return the root element of the loaded FXML file.
     * @throws IOException if an I/O error occurs while loading the FXML file.
     */
    public <T> T load(String fxmlPath, ResourceBundle bundle) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath), bundle);
        loader.setControllerFactory(injector::getInstance);
        return loader.load();
    }
}
