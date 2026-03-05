package ch.supsi.os.backend.service.impl;

import ch.supsi.os.backend.repository.api.IAboutRepository;
import ch.supsi.os.backend.service.api.IAboutService;
import ch.supsi.os.backend.service.api.ITranslationService;
import ch.supsi.os.backend.service.domain.AboutInfo;
import com.google.inject.Inject;
import com.google.inject.Singleton;

/**
 * Implementation of the {@link IAboutService} interface for managing application "About" information.
 * <p>
 * This service retrieves and stores application metadata such as version, build date, and developer information,
 * leveraging both the {@link IAboutRepository} for data retrieval and the {@link ITranslationService} for localization.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class AboutService implements IAboutService {

    /**
     * The repository used to retrieve "About" information properties.
     */
    private final IAboutRepository aboutPropertiesRepository;

    /**
     * The translation service for localizing build date and other data.
     */
    private final ITranslationService translationService;

    /**
     * The {@link AboutInfo} object containing application metadata.
     */
    private final AboutInfo aboutInfo;

    /**
     * Constructs an {@link AboutService} instance with the specified dependencies.
     *
     * @param aboutPropertiesRepository the repository for retrieving "About" information
     * @param translationService        the translation service for localization
     */
    @Inject
    public AboutService(IAboutRepository aboutPropertiesRepository,
                        ITranslationService translationService) {
        this.aboutPropertiesRepository = aboutPropertiesRepository;
        this.translationService = translationService;
        this.aboutInfo = new AboutInfo(
                aboutPropertiesRepository.getNumberVersion(),
                aboutPropertiesRepository.getBuildDate(
                        translationService.getCurrentResourceBundle().getLocale().getLanguage()
                ),
                aboutPropertiesRepository.getDevelopers()
        );
    }

    /**
     * Retrieves the "About" information for the application.
     *
     * @return an {@link AboutInfo} object containing version, build date, and developer information
     */
    @Override
    public AboutInfo getAboutInfo() {
        return aboutInfo;
    }
}
