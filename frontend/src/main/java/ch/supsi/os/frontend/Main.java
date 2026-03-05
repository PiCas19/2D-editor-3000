package ch.supsi.os.frontend;

/**
 * The {@code Main} class serves as the entry point for the application.
 *
 * <p>It delegates the execution to {@code MainFX}, which is the main class
 * responsible for launching the JavaFX application.</p>
 *
 * <p><b>Responsibilities:</b></p>
 * <ul>
 *   <li>Provide a simple entry point to start the application.</li>
 *   <li>Ensure the JavaFX application is launched correctly.</li>
 * </ul>
 *
 * @see MainFX
 *
 * @author Luca Del Curto
 * @author Pierpaolo Casati
 * @author Mattia Christen
 */
public class Main {

    /**
     * The main method is the entry point of the application.
     *
     * @param args the command-line arguments passed to the application
     */
    public static void main(String[] args) {
        MainFX.main(args);
    }
}
