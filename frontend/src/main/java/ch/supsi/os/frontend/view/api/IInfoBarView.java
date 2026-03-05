package ch.supsi.os.frontend.view.api;

/**
 * The {@code IInfoBarView} interface defines the methods required for managing
 * and updating the information bar in the view layer.
 * It allows setting a new status message to display in the information bar.
 *
 * <p><b>Responsibilities:</b></p>
 * <ul>
 *   <li>Update the status message displayed in the info bar.</li>
 * </ul>
 *
 * @author Luca Del Curto
 * @author Pierpaolo Casati
 * @author Mattia Christen
 */
public interface IInfoBarView {

    /**
     * Updates the status message displayed in the information bar.
     *
     * @param status the new status message to be displayed
     */
    void update(String status);
}
