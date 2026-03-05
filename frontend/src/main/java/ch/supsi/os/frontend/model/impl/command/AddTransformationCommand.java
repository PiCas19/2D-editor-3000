package ch.supsi.os.frontend.model.impl.command;

import ch.supsi.os.backend.application.TransformationController;
import ch.supsi.os.frontend.controller.PipelineController;
import ch.supsi.os.frontend.model.api.ICommand;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.api.IEventListener;
import com.google.inject.Inject;

/**
 * Command to add a transformation to the pipeline.
 *
 * <p>This command listens for specific events and, if the event corresponds to an
 * available transformation, executes the action to add the transformation to the pipeline.</p>
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public class AddTransformationCommand implements ICommand, IEventListener {

    private final PipelineController pipelineController;
    private final TransformationController transformationController;
    private String transformationToAdd;

    /**
     * Constructs an {@code AddTransformationCommand} with the required controllers.
     *
     * @param pipelineController the controller responsible for managing the pipeline.
     * @param transformationController the controller providing available transformations.
     */
    @Inject
    public AddTransformationCommand(PipelineController pipelineController, TransformationController transformationController) {
        this.pipelineController = pipelineController;
        this.transformationController = transformationController;
    }

    /**
     * Executes the command to add a transformation to the pipeline.
     */
    @Override
    public void execute() {
        pipelineController.addTransformation(transformationToAdd);
    }

    /**
     * Attempts to handle an incoming event by checking if it matches an available transformation.
     *
     * <p>If the event name corresponds to an available transformation, the command is executed
     * to add the transformation to the pipeline.</p>
     *
     * @param IEvent the event to process.
     */
    @Override
    public void tryToHandleEvent(IEvent IEvent) {
        String eventName = IEvent.getName();
        if (transformationController.getAvailableTransformations().contains(eventName)) {
            this.transformationToAdd = IEvent.getName();
            execute();
        }
    }
}
