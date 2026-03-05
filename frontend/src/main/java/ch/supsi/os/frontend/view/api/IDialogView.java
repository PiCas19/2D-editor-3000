package ch.supsi.os.frontend.view.api;

/**
 * Interface for displaying dialog views to the user.
 *
 * <p>This interface defines a method for showing a confirmation dialog with a title and message,
 * and returning the user's response.</p>
 *
 * <p>Authors: Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public interface IDialogView {

    /**
     * Displays a confirmation dialog to the user.
     *
     * <p>The dialog presents the user with a title and a message, along with options to confirm or cancel.</p>
     *
     * @param title the title of the dialog window.
     * @param message the message displayed in the dialog.
     * @return {@code true} if the user confirms, {@code false} otherwise.
     */
    boolean showConfirmationDialog(String title, String message);
}
