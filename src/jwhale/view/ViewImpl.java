package jwhale.view;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import jwhale.controller.Controller;
import jwhale.view.controller.SceneController;

public class ViewImpl implements View {

    private static final Double MIN_WIDTH = 600.00;
    private static final Double MIN_HEIGHT = 500.00;
    private static final String TITLE = "JWhale";
    private final Stage stage;
    private final Controller controller;

    public ViewImpl(final Stage stage, final Controller controller) {
      this.stage = stage;
      this.controller = controller;
    }

    @Override
    public final void launch() {
        loadScene(AppScene.MAIN_SCENE);
        stage.setMinWidth(MIN_WIDTH);
        stage.setMinHeight(MIN_HEIGHT);
        stage.setTitle(TITLE);
        stage.getIcons().add(new Image(ClassLoader.getSystemClassLoader().getResourceAsStream("icon.png")));
        stage.show();
    }

    @Override
    public final void loadScene(final AppScene scene) {
        try {
            final FXMLLoader loader = new FXMLLoader(ClassLoader.getSystemResource(scene.getScenePath()));
            final Parent root = loader.load();
            final SceneController sc = loader.getController();
            sc.setView(this);
            sc.setController(this.controller);
            final Scene s = new Scene(root);
            stage.setScene(s);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @Override
    public final Stage getStage() {
        return stage;
    }

}
