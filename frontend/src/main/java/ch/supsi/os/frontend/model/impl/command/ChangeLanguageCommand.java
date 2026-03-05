package ch.supsi.os.frontend.model.impl.command;

import ch.supsi.os.frontend.controller.LifecycleController;
import ch.supsi.os.frontend.controller.PreferencesController;
import ch.supsi.os.frontend.controller.TranslationController;
import ch.supsi.os.frontend.model.api.ICommand;
import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.api.IEventListener;
import com.google.inject.Inject;

/**
 * Command to change the application's language.
 *
 * <p>This command listens for language change events and, upon receiving a valid language code,
 * updates the preferences and requests an application restart to apply the new language.</p>
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public class ChangeLanguageCommand implements ICommand, IEventListener {

    private final PreferencesController preferencesController;
    private final LifecycleController lifecycleController;
    private final TranslationController translationController;
    private String languageCode;

    /**
     * Constructs a {@code ChangeLanguageCommand} with the necessary controllers.
     *
     * @param preferencesController the controller responsible for managing language preferences.
     * @param lifecycleController the controller responsible for managing application lifecycle operations.
     * @param translationController the controller responsible for handling translations.
     */
    @Inject
    public ChangeLanguageCommand(PreferencesController preferencesController, LifecycleController lifecycleController, TranslationController translationController) {
        this.preferencesController = preferencesController;
        this.lifecycleController = lifecycleController;
        this.translationController = translationController;
    }

    /**
     * Executes the command to change the application's language.
     *
     * <p>This involves updating the language preference and requesting an application restart
     * to apply the change.</p>
     */
    @Override
    public void execute() {
        preferencesController.changeLanguage(languageCode);
        lifecycleController.requestRestartForLanguage();
    }

    /**
     * Attempts to handle an incoming event to change the language.
     *
     * <p>If the event name matches a valid language code, the command is executed to update
     * the language preference and restart the application.</p>
     *
     * @param IEvent the event containing the language code.
     */
    @Override
    public void tryToHandleEvent(IEvent IEvent) {
        String eventName = IEvent.getName();
        switch (eventName) {
            case "en-US", "fr-CH", "it-CH", "de-CH" -> {
                this.languageCode = eventName;
                execute();
            }
        }
    }
}
