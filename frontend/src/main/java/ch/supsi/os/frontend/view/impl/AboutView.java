package ch.supsi.os.frontend.view.impl;

import ch.supsi.os.frontend.controller.TranslationController;
import ch.supsi.os.frontend.model.impl.domain.AboutInfo;
import ch.supsi.os.frontend.model.impl.domain.Developer;
import ch.supsi.os.frontend.view.api.IAboutView;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

/**
 * The {@code AboutView} class implements the {@link IAboutView} interface and
 * represents the "About" dialog of the application. It displays application
 * version, build date, and developer information.
 *
 * <p><b>Responsibilities:</b></p>
 * <ul>
 *   <li>Initialize and load the "About" view layout from FXML.</li>
 *   <li>Display application details like version, build date, and developers.</li>
 *   <li>Provide a modal dialog window for the "About" section.</li>
 * </ul>
 *
 * <p>This class is annotated with {@code @Singleton}, ensuring that a single
 * instance is used throughout the application.</p>
 *
 * @author Luca Del Curto
 * @author Pierpaolo Casati
 * @author Mattia Christen
 */
@Singleton
public class AboutView implements IAboutView {
    private final TranslationController translationController;
    private Parent root;
    private Stage aboutStage;

    @FXML
    private Label versionLabel;
    @FXML
    private Label buildDateLabel;
    @FXML
    private VBox developersContainer;

    /**
     * Constructs an {@code AboutView} instance and initializes the "About" view layout.
     *
     * @param translationController the {@link TranslationController} used for handling translations
     */
    @Inject
    public AboutView(TranslationController translationController) {
        this.translationController = translationController;
        initializeView();
    }

    /**
     * Initializes the "About" view by loading the FXML layout and configuring the stage.
     */
    private void initializeView() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    getClass().getResource("/view/AboutView.fxml"),
                    translationController.getCurrentResourceBundle()
            );
            fxmlLoader.setController(this);
            this.root = fxmlLoader.load();

            this.aboutStage = new Stage();
            this.aboutStage.setMinHeight(300);
            this.aboutStage.setMinWidth(500);
            this.aboutStage.setTitle(translationController.translate("About"));
            this.aboutStage.initModality(Modality.APPLICATION_MODAL);
            this.aboutStage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Displays the "About" dialog with the provided application details.
     *
     * @param aboutInfo the {@link AboutInfo} object containing application details
     */
    @Override
    public void showAbout(AboutInfo aboutInfo) {
        try {
            versionLabel.setText(translationController.translate("Version") + " " + aboutInfo.getVersion());
            buildDateLabel.setText(translationController.translate("BuildDate") + " " + aboutInfo.getBuildDate());
            populateDevelopersVBox(aboutInfo.getDevelopers());
            aboutStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Populates the VBox container with a list of developer information.
     *
     * @param developers the {@link List} of {@link Developer} objects to display
     */
    private void populateDevelopersVBox(List<Developer> developers) {
        developersContainer.getChildren().clear(); // Clear previous content
        for (Developer developer : developers) {
            String role = developer.getRole();
            String capitalizedRole = role.substring(0, 1).toUpperCase() + role.substring(1).toLowerCase();
            Label developerLabel = new Label(developer.getName() + " - " + developer.getEmail() + " (" + translationController.translate(capitalizedRole) + ")");
            developerLabel.setStyle("-fx-text-fill: white;");
            developersContainer.getChildren().add(developerLabel);
        }
    }
}
