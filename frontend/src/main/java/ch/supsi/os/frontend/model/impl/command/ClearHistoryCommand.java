package ch.supsi.os.frontend.model.impl.command;

import ch.supsi.os.frontend.controller.HistoryController;
import ch.supsi.os.frontend.model.api.ICommand;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.api.IEventListener;
import com.google.inject.Inject;

/**
 * Command to clear the history.
 *
 * <p>This command listens for a "clearHistory" event and triggers the clearing of the history
 * through the associated {@link HistoryController}.</p>
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public class ClearHistoryCommand implements ICommand, IEventListener {

    private final HistoryController historyController;

    /**
     * Constructs a {@code ClearHistoryCommand} with the specified {@link HistoryController}.
     *
     * @param historyController the controller responsible for managing the history.
     */
    @Inject
    public ClearHistoryCommand(HistoryController historyController) {
        this.historyController = historyController;
    }

    /**
     * Executes the command to clear the history.
     *
     * <p>Calls the {@link HistoryController#clear()} method to remove all entries from the history.</p>
     */
    @Override
    public void execute() {
        historyController.clear();
    }

    /**
     * Attempts to handle an incoming event to clear the history.
     *
     * <p>If the event's name is "clearHistory", the command is executed to clear the history.</p>
     *
     * @param IEvent the event to handle.
     */
    @Override
    public void tryToHandleEvent(IEvent IEvent) {
        String eventName = IEvent.getName();
        if (eventName.equals("clearHistory")) {
            execute();
        }
    }
}
