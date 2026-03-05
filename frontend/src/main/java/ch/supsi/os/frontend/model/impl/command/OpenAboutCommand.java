package ch.supsi.os.frontend.model.impl.command;

import ch.supsi.os.frontend.controller.AboutController;
import ch.supsi.os.frontend.model.api.ICommand;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.api.IEventListener;
import com.google.inject.Inject;

/**
 * Command to open the "About" section of the application.
 *
 * <p>This command listens for an "openAbout" event and triggers the display
 * of the "About" section through the {@link AboutController}.</p>
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public class OpenAboutCommand implements ICommand, IEventListener {

    private final AboutController aboutController;

    /**
     * Constructs an {@code OpenAboutCommand} with the specified {@link AboutController}.
     *
     * @param aboutController the controller responsible for managing the "About" section.
     */
    @Inject
    public OpenAboutCommand(AboutController aboutController) {
        this.aboutController = aboutController;
    }

    /**
     * Executes the command to display the "About" section.
     *
     * <p>This method invokes the {@link AboutController#showAbout()} method to open
     * the application's "About" section.</p>
     */
    @Override
    public void execute() {
        aboutController.showAbout();
    }

    /**
     * Attempts to handle an incoming event for opening the "About" section.
     *
     * <p>If the event's name is "openAbout", the command is executed to trigger the display
     * of the "About" section.</p>
     *
     * @param IEvent the event to handle.
     */
    @Override
    public void tryToHandleEvent(IEvent IEvent) {
        if (IEvent.getName().equals("openAbout")) {
            execute();
        }
    }
}
