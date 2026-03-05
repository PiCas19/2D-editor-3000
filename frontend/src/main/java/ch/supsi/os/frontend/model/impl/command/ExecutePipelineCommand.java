package ch.supsi.os.frontend.model.impl.command;

import ch.supsi.os.frontend.controller.PipelineController;
import ch.supsi.os.frontend.model.api.ICommand;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.api.IEventListener;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.google.inject.Inject;

/**
 * Command to execute the pipeline.
 *
 * <p>This command listens for an "executePipeline" event and triggers the execution of the
 * pipeline through the associated {@link PipelineController}.</p>
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public class ExecutePipelineCommand implements ICommand, IEventListener {

    private final PipelineController pipelineController;

    /**
     * Constructs an {@code ExecutePipelineCommand} with the specified {@link PipelineController}.
     *
     * @param pipelineController the controller responsible for managing the pipeline execution.
     */
    @Inject
    public ExecutePipelineCommand(PipelineController pipelineController) {
        this.pipelineController = pipelineController;
    }

    /**
     * Executes the command to run the pipeline.
     *
     * <p>Calls the {@link PipelineController#executePipeline()} method to process the transformations
     * in the pipeline.</p>
     *
     * @throws JsonProcessingException if an error occurs during JSON processing.
     */
    @Override
    public void execute() throws JsonProcessingException {
        pipelineController.executePipeline();
    }

    /**
     * Attempts to handle an incoming event to execute the pipeline.
     *
     * <p>If the event's name is "executePipeline", the command is executed to run the pipeline.</p>
     *
     * @param event the event to handle.
     * @throws JsonProcessingException if an error occurs during JSON processing.
     */
    @Override
    public void tryToHandleEvent(IEvent event) throws JsonProcessingException {
        if (event.getName().equals("executePipeline")) {
            execute();
        }
    }
}
