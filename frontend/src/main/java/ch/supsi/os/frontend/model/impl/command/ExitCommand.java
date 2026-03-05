package ch.supsi.os.frontend.model.impl.command;

import ch.supsi.os.frontend.controller.LifecycleController;
import ch.supsi.os.frontend.model.api.ICommand;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.api.IEventListener;
import com.google.inject.Inject;

/**
 * Command to handle application exit requests.
 *
 * <p>This command listens for an "exit" event and triggers the application's exit process
 * through the {@link LifecycleController}.</p>
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public class ExitCommand implements ICommand, IEventListener {

    private final LifecycleController exitController;

    /**
     * Constructs an {@code ExitCommand} with the specified {@link LifecycleController}.
     *
     * @param exitController the controller responsible for managing application lifecycle actions.
     */
    @Inject
    public ExitCommand(LifecycleController exitController) {
        this.exitController = exitController;
    }

    /**
     * Executes the command to request application exit.
     *
     * <p>This method invokes the {@link LifecycleController#requestExit()} method to confirm and handle
     * the application's shutdown process.</p>
     */
    @Override
    public void execute() {
        exitController.requestExit();
    }

    /**
     * Attempts to handle an incoming event for application exit.
     *
     * <p>If the event's name is "exit", the command is executed to trigger the exit process.</p>
     *
     * @param IEvent the event to handle.
     */
    @Override
    public void tryToHandleEvent(IEvent IEvent) {
        String eventName = IEvent.getName();
        switch (eventName) {
            case "exit" -> execute();
        }
    }
}
