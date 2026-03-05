package ch.supsi.os.backend.application;

import ch.supsi.os.backend.service.api.IAboutService;
import ch.supsi.os.backend.service.api.ISerializerService;
import ch.supsi.os.backend.service.domain.AboutInfo;
import com.google.inject.Inject;
import com.google.inject.Singleton;

/**
 * Controller for managing application information.
 * <p>
 * This class utilizes the services {@link IAboutService} and {@link ISerializerService}
 * to retrieve and serialize information about the application.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class AboutController {

    /**
     * Service used to retrieve application information.
     */
    private final IAboutService aboutService;

    /**
     * Service used to serialize information.
     */
    private final ISerializerService serializerService;

    /**
     * Constructor for dependency injection.
     *
     * @param aboutService      the service used to fetch application information
     * @param serializerService the service used to serialize the application information
     */
    @Inject
    public AboutController(IAboutService aboutService, ISerializerService serializerService) {
        this.aboutService = aboutService;
        this.serializerService = serializerService;
    }

    /**
     * Retrieves the application information in serialized format.
     *
     * @return a string representing the serialized application information
     */
    public String getAboutInfo() {
        AboutInfo aboutInfo = aboutService.getAboutInfo();
        return serializerService.serialize(aboutInfo);
    }
}
