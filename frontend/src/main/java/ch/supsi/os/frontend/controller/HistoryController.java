package ch.supsi.os.frontend.controller;

import ch.supsi.os.frontend.model.api.ITranslationModel;
import ch.supsi.os.frontend.view.api.IHistoryView;
import ch.supsi.os.frontend.view.api.IInfoBarView;
import com.google.inject.Inject;
import com.google.inject.Singleton;

/**
 * The {@code HistoryController} class manages the interactions
 * between the {@link IHistoryView}, {@link IInfoBarView}, and {@link ITranslationModel}.
 * It provides functionality to clear the history and update the info bar with a translated message.
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
@Singleton
public class HistoryController {
    private final IHistoryView historyView;
    private final IInfoBarView infoBarView;
    private final ITranslationModel translationModel;

    /**
     * Constructs a new {@code HistoryController} with the specified view components and translation model.
     *
     * @param historyView      the {@link IHistoryView} responsible for displaying the operation history.
     * @param infoBarView      the {@link IInfoBarView} responsible for providing feedback to the user.
     * @param translationModel the {@link ITranslationModel} used for translating messages.
     */
    @Inject
    public HistoryController(IHistoryView historyView, IInfoBarView infoBarView, ITranslationModel translationModel) {
        this.historyView = historyView;
        this.infoBarView = infoBarView;
        this.translationModel = translationModel;
    }

    /**
     * Clears the history in the view and updates the info bar with a translated "History Cleared" message.
     */
    public void clear() {
        historyView.clear();
        infoBarView.update(translationModel.translate("HistoryCleared"));
    }
}
