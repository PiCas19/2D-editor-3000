package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.api.IAboutModel;
import ch.supsi.os.frontend.model.impl.domain.AboutInfo;
import ch.supsi.os.frontend.view.api.IAboutView;
import com.google.inject.Inject;
import com.google.inject.Singleton;

/**
 * The {@code AboutController} class is responsible for managing interactions
 * between the {@link IAboutModel} and the {@link IAboutView}.
 * It retrieves information about the application and passes it to the view for display.
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
@Singleton
public class AboutController {

    private final IAboutModel model;
    private final IAboutView view;

    /**
     * Constructs a new {@code AboutController} with the specified model and view.
     *
     * @param model the {@link IAboutModel} that provides information about the application.
     * @param view  the {@link IAboutView} that displays the application information.
     */
    @Inject
    public AboutController(IAboutModel model, IAboutView view) {
        this.model = model;
        this.view = view;
    }

    /**
     * Retrieves information about the application from the model
     * and passes it to the view to be displayed.
     */
    public void showAbout() {
        AboutInfo aboutInfo = model.getAboutInfo();
        view.showAbout(aboutInfo);
    }
}
