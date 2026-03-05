package ch.supsi.os.frontend.model.impl.command;

import ch.supsi.os.frontend.controller.PipelineController;
import ch.supsi.os.frontend.model.api.ICommand;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.api.IEventListener;
import com.google.inject.Inject;

/**
 * Command to clear the pipeline.
 *
 * <p>This command listens for a "clearPipeline" event and triggers the clearing of the pipeline
 * through the associated {@link PipelineController}.</p>
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public class ClearPipelineCommand implements ICommand, IEventListener {

    private final PipelineController pipelineController;

    /**
     * Constructs a {@code ClearPipelineCommand} with the specified {@link PipelineController}.
     *
     * @param pipelineController the controller responsible for managing the pipeline.
     */
    @Inject
    public ClearPipelineCommand(PipelineController pipelineController) {
        this.pipelineController = pipelineController;
    }

    /**
     * Executes the command to clear the pipeline.
     *
     * <p>Calls the {@link PipelineController#clearPipeline()} method to remove all transformations
     * from the pipeline.</p>
     */
    @Override
    public void execute() {
        pipelineController.clearPipeline();
    }

    /**
     * Attempts to handle an incoming event to clear the pipeline.
     *
     * <p>If the event's name is "clearPipeline", the command is executed to clear the pipeline.</p>
     *
     * @param IEvent the event to handle.
     */
    @Override
    public void tryToHandleEvent(IEvent IEvent) {
        if (IEvent.getName().equals("clearPipeline")) {
            execute();
        }
    }
}
