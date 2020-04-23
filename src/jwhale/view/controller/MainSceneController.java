package jwhale.view.controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import jwhale.controller.Controller;
import jwhale.view.AppScene;
import jwhale.view.View;

public class MainSceneController extends SceneControllerImpl {

    @FXML
    private Button button;
    @FXML
    private TextArea text;
    private Controller controller;
    private View view;

    public final void initialize() {
        Platform.runLater(() -> {
            controller = this.getController();
            view = this.getView();
            button.setOnAction(e -> {
                view.loadScene(AppScene.ENV_WORK);
             });
            text.appendText(controller.getOS());
        });
    }
}
