package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.api.IPreferencesModel;
import ch.supsi.os.frontend.model.api.ITranslationModel;
import ch.supsi.os.frontend.view.api.IInfoBarView;
import com.google.inject.Inject;
import com.google.inject.Singleton;

/**
 * Controller for managing user preferences, such as language settings.
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
@Singleton
public class PreferencesController {

    private final IPreferencesModel model;
    private final IInfoBarView infoBarView;
    private final ITranslationModel translationModel;

    /**
     * Constructs a {@code PreferencesController} with dependencies injected via Guice.
     *
     * @param model            the preferences model for managing user settings
     * @param infoBarView      the view responsible for displaying messages in the info bar
     * @param translationModel the model responsible for translating messages
     */
    @Inject
    public PreferencesController(IPreferencesModel model, IInfoBarView infoBarView, ITranslationModel translationModel) {
        this.model = model;
        this.infoBarView = infoBarView;
        this.translationModel = translationModel;
        loadPreferences();
    }

    /**
     * Changes the application's language and updates the info bar to reflect the change.
     *
     * @param languageCode the ISO language code of the new language
     */
    public void changeLanguage(String languageCode) {
        model.changeLanguage(languageCode);
        infoBarView.update(String.format(translationModel.translate("LanguageChanged"), languageCode));
    }

    /**
     * Loads the user's preferences from the underlying model.
     */
    public void loadPreferences() {
        model.loadPreferences();
    }

    /**
     * Retrieves the current language set in the application.
     *
     * @return the ISO language code of the current language
     */
    public String getCurrentLanguage() {
        return model.getCurrentLanguage();
    }
}
