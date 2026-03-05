package ch.supsi.os.frontend.view.impl;

import ch.supsi.os.frontend.Main;
import ch.supsi.os.frontend.controller.LifecycleController;
import ch.supsi.os.frontend.view.api.ILifecycleView;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import javafx.application.Platform;

import java.io.File;
import java.util.ArrayList;

/**
 * The {@code LifecycleView} class implements the {@link ILifecycleView} interface
 * and provides functionality for managing the lifecycle of the application.
 *
 * <p><b>Responsibilities:</b></p>
 * <ul>
 *   <li>Exit the application gracefully.</li>
 *   <li>Restart the application, either from an executable JAR or from the IDE.</li>
 * </ul>
 *
 * <p>This class is annotated with {@code @Singleton}, ensuring that a single
 * instance is used throughout the application.</p>
 *
 * @see ILifecycleView
 * @see Platform
 * @see ProcessBuilder
 *
 * @author Luca Del Curto
 * @author Pierpaolo Casati
 * @author Mattia Christen
 */
@Singleton
public class LifecycleView implements ILifecycleView {

    /**
     * Constructs a {@code LifecycleView} instance.
     */
    @Inject
    public LifecycleView() {}

    /**
     * Exits the application gracefully.
     */
    @Override
    public void exit() {
        Platform.exit();
    }

    /**
     * Restarts the application by re-launching the current JAR or re-invoking
     * the main class, depending on whether the application is running from an
     * executable JAR or within an IDE.
     *
     * <p>This method uses {@link ProcessBuilder} to start a new process and
     * terminates the current application using {@link Platform#exit()}.</p>
     *
     * @see System#getProperty(String)
     * @see File
     * @see ProcessBuilder
     */
    @Override
    public void restart() {
        try {
            final String javaBin = System.getProperty("java.home") + File.separator + "bin" + File.separator + "java";
            final File currentJar = new File(LifecycleController.class.getProtectionDomain().getCodeSource().getLocation().toURI());

            if (currentJar.getName().endsWith(".jar")) {
                // Running from an executable JAR
                final ArrayList<String> command = new ArrayList<>();
                command.add(javaBin);
                command.add("-jar");
                command.add(currentJar.getPath());
                new ProcessBuilder(command).start();
            } else {
                // Running from the IDE
                final ArrayList<String> command = new ArrayList<>();
                command.add(javaBin);
                command.add("-cp");
                command.add(System.getProperty("java.class.path"));
                command.add(Main.class.getName());
                new ProcessBuilder(command).start();
            }
            Platform.exit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
