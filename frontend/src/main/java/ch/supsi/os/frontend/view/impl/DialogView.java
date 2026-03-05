package ch.supsi.os.frontend.view.impl;

import ch.supsi.os.frontend.view.api.IDialogView;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DialogPane;

import java.util.Optional;

/**
 * The {@code DialogView} class implements the {@link IDialogView} interface
 * and provides methods for displaying various types of dialogs in the application.
 *
 * <p><b>Responsibilities:</b></p>
 * <ul>
 *   <li>Display a confirmation dialog to the user and return their response.</li>
 * </ul>
 *
 * <p>This class is annotated with {@code @Singleton}, ensuring that a single
 * instance is used throughout the application.</p>
 *
 * @see IDialogView
 * @see Alert
 * @see DialogPane
 *
 * @author Luca Del Curto
 * @author Pierpaolo Casati
 * @author Mattia Christen
 */
@Singleton
public class DialogView implements IDialogView {

    /**
     * Constructs a {@code DialogView} instance.
     */
    @Inject
    public DialogView() {}

    /**
     * Displays a confirmation dialog to the user with the specified title and message.
     *
     * @param title   the title of the dialog
     * @param message the message content of the dialog
     * @return {@code true} if the user confirms, {@code false} otherwise
     */
    @Override
    public boolean showConfirmationDialog(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        // Apply custom CSS to the dialog
        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.getStylesheets().add(
                getClass().getResource("/css/dialog.css").toExternalForm());

        Optional<ButtonType> result = alert.showAndWait();
        return result.isPresent() && result.get() == ButtonType.OK;
    }
}
