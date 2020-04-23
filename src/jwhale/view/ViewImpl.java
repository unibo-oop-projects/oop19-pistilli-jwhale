package jwhale.view;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import jwhale.controller.Controller;
import jwhale.view.controller.SceneController;

public class ViewImpl implements View {

//    private static final Double MIN_WIDTH = 300.00;
//    private static final Double MIN_HEIGHT = 275.00;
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
        stage.setTitle(TITLE);
        stage.show();
    }

    @Override
    public final void loadScene(final AppScene scene) {
        try {
            FXMLLoader loader = new FXMLLoader(ClassLoader.getSystemResource(scene.getScenePath()));
            Parent root = loader.load();
            SceneController sc = loader.getController();
            sc.setView(this);
            sc.setController(this.controller);
            Scene s = new Scene(root);
            stage.setScene(s);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
