package ch.supsi.os.frontend.model.impl;

import ch.supsi.os.backend.application.AboutController;
import ch.supsi.os.frontend.model.api.IAboutModel;
import ch.supsi.os.frontend.model.impl.domain.AboutInfo;
import ch.supsi.os.frontend.view.impl.DeserializerJSON;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.Collections;

/**
 * Implementation of the {@link IAboutModel} interface that provides information about the application.
 *
 * <p>This class interacts with the backend {@link AboutController} to fetch application details
 * and uses a {@link DeserializerJSON} to parse the response into an {@link AboutInfo} object.</p>
 *
 * <p>Authors: Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class AboutModel implements IAboutModel {

    private final AboutController backendController;
    private final DeserializerJSON deserializer;
    private AboutInfo aboutInfo;

    /**
     * Constructs an {@code AboutModel} instance with the specified backend controller and JSON deserializer.
     *
     * @param backendController the backend controller used to fetch the application details.
     * @param deserializer the JSON deserializer used to parse the backend response.
     */
    @Inject
    public AboutModel(AboutController backendController, DeserializerJSON deserializer) {
        this.backendController = backendController;
        this.deserializer = deserializer;
        try {
            aboutInfo = deserializer.toAboutInfo(backendController.getAboutInfo());
        } catch (JsonProcessingException e) {
            // Initializes a default AboutInfo object in case of JSON parsing failure.
            aboutInfo = new AboutInfo("", "", Collections.emptyList());
        }
    }

    /**
     * Retrieves the application's "About" information.
     *
     * @return an {@link AboutInfo} object containing details about the application.
     */
    @Override
    public AboutInfo getAboutInfo() {
        return aboutInfo;
    }
}
