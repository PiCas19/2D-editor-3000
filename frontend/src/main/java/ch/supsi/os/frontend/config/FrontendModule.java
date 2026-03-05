package ch.supsi.os.frontend.config;

import ch.supsi.os.backend.application.*;
import ch.supsi.os.frontend.model.api.*;
import ch.supsi.os.frontend.model.impl.*;
import ch.supsi.os.frontend.view.api.*;
import ch.supsi.os.frontend.view.impl.*;
import com.google.inject.AbstractModule;

/**
 * The FrontendModule class is responsible for configuring the dependency injection bindings
 * for the frontend components of the application. It binds interfaces to their concrete
 * implementations, enabling the use of dependency injection in the project.
 * <p>
 * This module is implemented using Google Guice.
 * </p>
 *
 * <p>Authors:</p>
 * <ul>
 *     <li>Pierpaolo Casati</li>
 *     <li>Luca Del Curto</li>
 *     <li>Mattia Christen</li>
 * </ul>
 */
public class FrontendModule extends AbstractModule {

    /**
     * Configures the bindings for the frontend module.
     * This method binds controllers, models, and views to their respective implementations,
     * ensuring that the application is properly wired for dependency injection.
     */
    @Override
    protected void configure() {
        // Backend Controllers
        bind(AboutController.class);
        bind(ImageController.class);
        bind(PersistenceController.class);
        bind(PipelineController.class);
        bind(PreferencesController.class);
        bind(TransformationController.class);
        bind(TranslationController.class);

        // Frontend Controllers
        bind(ch.supsi.os.frontend.controller.HistoryController.class);
        bind(ch.supsi.os.frontend.controller.AboutController.class);
        bind(ch.supsi.os.frontend.controller.ImageController.class);
        bind(ch.supsi.os.frontend.controller.LifecycleController.class);
        bind(ch.supsi.os.frontend.controller.PersistenceController.class);
        bind(ch.supsi.os.frontend.controller.PipelineController.class);
        bind(ch.supsi.os.frontend.controller.PreferencesController.class);
        bind(ch.supsi.os.frontend.controller.TranslationController.class);

        // Models
        bind(IAboutModel.class).to(AboutModel.class);
        bind(IEventDispatcher.class).to(EventDispatcher.class);
        bind(IImageModel.class).to(ImageModel.class);
        bind(IPersistenceModel.class).to(PersistenceModel.class);
        bind(IPipelineModel.class).to(PipelineModel.class);
        bind(IPreferencesModel.class).to(PreferencesModel.class);
        bind(ITransformationModel.class).to(TransformationModel.class);
        bind(ITranslationModel.class).to(TranslationModel.class);

        // Views
        bind(IAboutView.class).to(AboutView.class);
        bind(IDeserializer.class).to(DeserializerJSON.class);
        bind(IDialogView.class).to(DialogView.class);
        bind(IInfoBarView.class).to(InfoBarView.class);
        bind(ILifecycleView.class).to(LifecycleView.class);
        bind(IToolbarView.class).to(ToolbarView.class);
        bind(IHistoryView.class).to(HistoryView.class);
    }
}
