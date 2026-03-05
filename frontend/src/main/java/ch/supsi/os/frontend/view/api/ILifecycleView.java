package ch.supsi.os.frontend.view.api;

/**
 * The {@code ILifecycleView} interface defines the methods required for managing
 * the lifecycle of the application view. It provides functionality to handle
 * exiting and restarting the view.
 *
 * <p><b>Responsibilities:</b></p>
 * <ul>
 *   <li>Exit the application view gracefully.</li>
 *   <li>Restart the application view.</li>
 * </ul>
 *
 * @author Luca Del Curto
 * @author Pierpaolo Casati
 * @author Mattia Christen
 */
public interface ILifecycleView {

    /**
     * Exits the application view gracefully, performing any necessary cleanup.
     */
    void exit();

    /**
     * Restarts the application view, reinitializing its state as needed.
     */
    void restart();
}
