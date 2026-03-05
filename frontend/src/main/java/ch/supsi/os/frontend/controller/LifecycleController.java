package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.api.ITranslationModel;
import ch.supsi.os.frontend.view.api.IDialogView;
import ch.supsi.os.frontend.view.api.ILifecycleView;
import com.google.inject.Inject;
import com.google.inject.Singleton;

/**
 * Handles lifecycle-related actions such as exiting or restarting the application.
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
@Singleton
public class LifecycleController {

    private final IDialogView dialogView;
    private final ILifecycleView lifecycleView;
    private final ITranslationModel translationModel;

    /**
     * Constructs a {@code LifecycleController} with dependencies injected via Guice.
     *
     * @param dialogView       the view responsible for displaying confirmation dialogs
     * @param lifecycleView    the view responsible for managing application lifecycle actions (e.g., exit, restart)
     * @param translationModel the model responsible for translating messages
     */
    @Inject
    public LifecycleController(IDialogView dialogView, ILifecycleView lifecycleView, ITranslationModel translationModel) {
        this.dialogView = dialogView;
        this.lifecycleView = lifecycleView;
        this.translationModel = translationModel;
    }

    /**
     * Requests user confirmation to exit the application. If confirmed, it triggers the application exit.
     */
    public void requestExit() {
        if (dialogView.showConfirmationDialog(
                translationModel.translate("Exit"),
                translationModel.translate("ExitConfirmationMessage"))) {
            lifecycleView.exit();
        }
    }

    /**
     * Requests user confirmation to restart the application for language changes.
     * If confirmed, it triggers the application restart.
     */
    public void requestRestartForLanguage() {
        if (dialogView.showConfirmationDialog(
                translationModel.translate("LanguageChange"),
                translationModel.translate("LanguageChangeRestartConfirmationMessage"))) {
            lifecycleView.restart();
        }
    }
}
