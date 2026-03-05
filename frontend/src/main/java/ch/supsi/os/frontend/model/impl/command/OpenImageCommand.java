package ch.supsi.os.frontend.model.impl.command;

import ch.supsi.os.frontend.controller.ImageController;
import ch.supsi.os.frontend.model.api.ICommand;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.api.IEventListener;
import com.google.inject.Inject;

/**
 * Command to open an image file in the application.
 *
 * <p>This command listens for an "openImage" event and triggers the
 * image opening process via the {@link ImageController}.</p>
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public class OpenImageCommand implements ICommand, IEventListener {
    private final ImageController imageController;

    /**
     * Constructs an {@code OpenImageCommand} with the specified {@link ImageController}.
     *
     * @param imageController the controller responsible for managing image operations.
     */
    @Inject
    public OpenImageCommand(ImageController imageController) {
        this.imageController = imageController;
    }

    /**
     * Executes the command to open an image file.
     *
     * <p>This method invokes the {@link ImageController#openImage()} method to display
     * a file chooser and load the selected image into the application.</p>
     */
    @Override
    public void execute() {
        imageController.openImage();
    }

    /**
     * Attempts to handle an incoming event for opening an image.
     *
     * <p>If the event's name is "openImage", the command is executed to trigger the
     * process of selecting and loading an image file.</p>
     *
     * @param IEvent the event to handle.
     */
    @Override
    public void tryToHandleEvent(IEvent IEvent) {
        if (IEvent.getName().equals("openImage")) {
            execute();
        }
    }
}
