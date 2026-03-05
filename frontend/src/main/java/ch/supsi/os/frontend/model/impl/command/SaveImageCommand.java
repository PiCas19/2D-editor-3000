package ch.supsi.os.frontend.model.impl.command;

import ch.supsi.os.frontend.controller.PersistenceController;
import ch.supsi.os.frontend.model.api.ICommand;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.api.IEventListener;
import com.google.inject.Inject;

/**
 * Command to save the current image to its existing file path.
 *
 * <p>This command listens for a "saveButton" event and triggers the
 * save process via the {@link PersistenceController}.</p>
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public class SaveImageCommand implements ICommand, IEventListener {
    private final PersistenceController persistenceController;

    /**
     * Constructs a {@code SaveImageCommand} with the specified {@link PersistenceController}.
     *
     * @param persistenceController the controller responsible for saving operations.
     */
    @Inject
    public SaveImageCommand(PersistenceController persistenceController) {
        this.persistenceController = persistenceController;
    }

    /**
     * Executes the command to save the current image to its existing file path.
     *
     * <p>This method invokes the {@link PersistenceController#save()} method to save
     * the image without requiring user input for the file path.</p>
     */
    @Override
    public void execute() {
        persistenceController.save();
    }

    /**
     * Attempts to handle an incoming event for saving the current image.
     *
     * <p>If the event's name is "saveButton", the command is executed to trigger the
     * save process.</p>
     *
     * @param IEvent the event to handle.
     */
    @Override
    public void tryToHandleEvent(IEvent IEvent) {
        if (IEvent.getName().equals("saveButton")) {
            execute();
        }
    }
}
