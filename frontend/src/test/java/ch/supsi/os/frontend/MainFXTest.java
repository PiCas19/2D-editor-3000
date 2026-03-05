package ch.supsi.os.frontend;

import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.isVisible;

public class MainFXTest extends AbstractMainGUITest {

    @Override
    public void start(final Stage stage) throws Exception {
        final MainFX main = new MainFX();
        main.init();
        main.start(stage);
    }

    @Test
    public void testToolbar() {
        step("test main toolbar", () -> {
            testMainScene();
            testFileMenu();
            testEditMenu();
            testLanguageMenu();
            testHelpMenu();
        });
    }

    private void testMainScene() {
        step("main scene components", () -> {
            verifyThat("#mainMenuBar", isVisible());
            verifyThat("#fileMenu", isVisible());
            verifyThat("#editMenu", isVisible());
            verifyThat("#languageMenu", isVisible());
            verifyThat("#helpMenu", isVisible());
        });
    }

    private void testFileMenu() {
        step("file menu", () -> {
            clickOn("#fileMenu");
            sleep(SLEEP_INTERVAL);

            MenuBar menuBar = lookup("#mainMenuBar").queryAs(MenuBar.class);
            Assertions.assertNotNull(menuBar);

            Menu fileMenu = menuBar.getMenus().stream()
                    .filter(menu -> "fileMenu".equals(menu.getId()))
                    .findFirst()
                    .orElse(null);
            Assertions.assertNotNull(fileMenu);

            MenuItem openMenuItem = fileMenu.getItems().stream()
                    .filter(item -> "openButton".equals(item.getId()))
                    .findFirst()
                    .orElse(null);
            Assertions.assertNotNull(openMenuItem);
            Assertions.assertFalse(openMenuItem.isDisable());

            MenuItem saveMenuItem = fileMenu.getItems().stream()
                    .filter(item -> "saveButton".equals(item.getId()))
                    .findFirst()
                    .orElse(null);
            Assertions.assertNotNull(saveMenuItem);
            Assertions.assertTrue(saveMenuItem.isDisable());

            MenuItem saveAsMenuItem = fileMenu.getItems().stream()
                    .filter(item -> "saveAsButton".equals(item.getId()))
                    .findFirst()
                    .orElse(null);
            Assertions.assertNotNull(saveAsMenuItem);
            Assertions.assertTrue(saveAsMenuItem.isDisable());

            MenuItem exitMenuItem = fileMenu.getItems().stream()
                    .filter(item -> "exitButton".equals(item.getId()))
                    .findFirst()
                    .orElse(null);
            Assertions.assertNotNull(exitMenuItem);
            Assertions.assertFalse(exitMenuItem.isDisable());
        });
    }

    private void testEditMenu() {
        step("edit menu", () -> {
            clickOn("#editMenu");
            sleep(SLEEP_INTERVAL);

            MenuBar menuBar = lookup("#mainMenuBar").queryAs(MenuBar.class);
            Assertions.assertNotNull(menuBar);

            Menu editMenu = menuBar.getMenus().stream()
                    .filter(menu -> "editMenu".equals(menu.getId()))
                    .findFirst()
                    .orElse(null);
            Assertions.assertNotNull(editMenu);

            String[] transformationButtonIds = {
                    "rotate_clockwise", "rotate_counterclockwise",
                    "negative", "flip_horizontal", "flip_vertical"
            };

            for (String id : transformationButtonIds) {
                MenuItem menuItem = editMenu.getItems().stream()
                        .filter(item -> id.equals(item.getId()))
                        .findFirst()
                        .orElse(null);
                Assertions.assertNotNull(menuItem);
                Assertions.assertFalse(menuItem.isDisable());
            }
        });
    }

    private void testLanguageMenu() {
        step("language menu", () -> {
            clickOn("#languageMenu");
            sleep(SLEEP_INTERVAL);
            MenuBar menuBar = lookup("#mainMenuBar").queryAs(MenuBar.class);
            Assertions.assertNotNull(menuBar);

            Menu languageMenu = menuBar.getMenus().stream()
                    .filter(menu -> "languageMenu".equals(menu.getId()))
                    .findFirst()
                    .orElse(null);
            Assertions.assertNotNull(languageMenu);

            String[] languageButtonIds = {"englishButton", "italianButton", "germanButton", "frenchButton"};

            for (String id : languageButtonIds) {
                MenuItem menuItem = languageMenu.getItems().stream()
                        .filter(item -> id.equals(item.getId()))
                        .findFirst()
                        .orElse(null);
                Assertions.assertNotNull(menuItem);
                Assertions.assertFalse(menuItem.isDisable());
            }
        });
    }

    private void testHelpMenu() {
        step("help menu", () -> {
            clickOn("#helpMenu");
            sleep(SLEEP_INTERVAL);
            MenuBar menuBar = lookup("#mainMenuBar").queryAs(MenuBar.class);
            Assertions.assertNotNull(menuBar);

            Menu helpMenu = menuBar.getMenus().stream()
                    .filter(menu -> "helpMenu".equals(menu.getId()))
                    .findFirst()
                    .orElse(null);
            Assertions.assertNotNull(helpMenu);

            MenuItem aboutMenuItem = helpMenu.getItems().stream()
                    .filter(item -> "aboutButton".equals(item.getId()))
                    .findFirst()
                    .orElse(null);
            Assertions.assertNotNull(aboutMenuItem);
            Assertions.assertFalse(aboutMenuItem.isDisable());
        });
    }
}
