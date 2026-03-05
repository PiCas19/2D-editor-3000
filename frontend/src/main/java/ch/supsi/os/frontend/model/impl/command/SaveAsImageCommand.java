package ch.supsi.os.frontend.model.impl.command;

import ch.supsi.os.frontend.controller.PersistenceController;
import ch.supsi.os.frontend.model.api.ICommand;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.api.IEventListener;
import com.google.inject.Inject;

/**
 * Command to save the current image with a new file name or location.
 *
 * <p>This command listens for a "saveAsButton" event and triggers the
 * save-as process via the {@link PersistenceController}.</p>
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public class SaveAsImageCommand implements ICommand, IEventListener {
    private final PersistenceController persistenceController;

    /**
     * Constructs a {@code SaveAsImageCommand} with the specified {@link PersistenceController}.
     *
     * @param persistenceController the controller responsible for saving operations.
     */
    @Inject
    public SaveAsImageCommand(PersistenceController persistenceController) {
        this.persistenceController = persistenceController;
    }

    /**
     * Executes the command to save the current image with a new name or location.
     *
     * <p>This method invokes the {@link PersistenceController#saveAs()} method to display
     * a save dialog and save the image to the selected path.</p>
     */
    @Override
    public void execute() {
        persistenceController.saveAs();
    }

    /**
     * Attempts to handle an incoming event for saving an image with a new name or location.
     *
     * <p>If the event's name is "saveAsButton", the command is executed to trigger the
     * save-as process.</p>
     *
     * @param IEvent the event to handle.
     */
    @Override
    public void tryToHandleEvent(IEvent IEvent) {
        if (IEvent.getName().equals("saveAsButton")) {
            execute();
        }
    }
}
