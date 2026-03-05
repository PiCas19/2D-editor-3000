package ch.supsi.os.frontend.view.api;

import javafx.collections.ObservableList;

/**
 * The {@code IHistoryView} interface defines the methods required for managing
 * the history of operations in the view layer. It allows adding operations to
 * the history and clearing the history as needed.
 *
 * <p><b>Responsibilities:</b></p>
 * <ul>
 *   <li>Add operations to the history view.</li>
 *   <li>Clear all operations from the history view.</li>
 * </ul>
 *
 * @author Luca Del Curto
 * @author Pierpaolo Casati
 * @author Mattia Christen
 */
public interface IHistoryView {

    /**
     * Adds a list of operations to the history view.
     *
     * @param operations an {@link ObservableList} containing the operations to be added
     */
    void addOperationsToHistory(ObservableList<String> operations);

    /**
     * Clears all operations from the history view.
     */
    void clear();
}
