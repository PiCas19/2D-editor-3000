package ch.supsi.os.frontend.view.impl;

import ch.supsi.os.frontend.view.api.IInfoBarView;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

/**
 * The {@code InfoBarView} class implements the {@link IInfoBarView} interface
 * and provides functionality for updating the information bar in the application's UI.
 *
 * <p><b>Responsibilities:</b></p>
 * <ul>
 *   <li>Display status messages in the information bar.</li>
 *   <li>Ensure thread-safe updates to the UI using JavaFX's {@code Platform.runLater()}.</li>
 * </ul>
 *
 * <p>This class is annotated with {@code @Singleton}, ensuring that a single
 * instance is used throughout the application.</p>
 *
 * @see IInfoBarView
 * @see Platform#runLater(Runnable)
 * @see Label
 *
 * @author Luca Del Curto
 * @author Pierpaolo Casati
 * @author Mattia Christen
 */
@Singleton
public class InfoBarView implements IInfoBarView {

    @FXML
    private Label statusLabel;

    /**
     * Constructs an {@code InfoBarView} instance.
     */
    @Inject
    public InfoBarView() {}

    /**
     * Updates the status message displayed in the information bar.
     *
     * <p>Updates are performed on the JavaFX Application Thread to ensure
     * thread safety when modifying the UI.</p>
     *
     * @param status the new status message to be displayed
     */
    @Override
    public void update(String status) {
        Platform.runLater(() -> statusLabel.setText(status));
    }
}
