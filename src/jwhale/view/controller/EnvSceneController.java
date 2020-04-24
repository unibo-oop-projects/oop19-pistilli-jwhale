package jwhale.view.controller;

import java.io.IOException;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Callback;
import jwhale.controller.ContainerPreView;
import jwhale.controller.Controller;
import jwhale.controller.EnvController;
import jwhale.model.connector.ConnectionException;
import jwhale.model.connector.DaemonResponseException;
import jwhale.model.engine.operations.object.Playback;
import jwhale.view.AppScene;
import jwhale.view.DialogUtils;
import jwhale.view.View;

public class EnvSceneController extends SceneControllerImpl {
    @FXML
    private MenuItem back;

    @FXML
    private ListView<ContainerPreView> listView;

    @FXML
    private Button start;

    @FXML
    private Button stop;

    @FXML
    private Button restart;

    @FXML
    private Button remove;

    private Controller controller;

    private View view;

    private EnvController envController;

    private ContainerPreView selected;

    public final void initialize() {
        Platform.runLater(() -> {
            controller = this.getController();
            view = this.getView();
            envController = controller.getEnvController(controller.getCurrentEnvName());
            listSetup();
            backAction();
            start.setGraphic(getBtnImg("start.png"));
            remove.setGraphic(getBtnImg("remove.png"));
            stop.setGraphic(getBtnImg("stop.png"));
            restart.setGraphic(getBtnImg("restart.png"));
            start.setOnAction(e -> {
                playBackAction(Playback.START);
                listSetup();
            });
            stop.setOnAction(e -> {
                playBackAction(Playback.STOP);
                listSetup();
            });
            restart.setOnAction(e -> {
                playBackAction(Playback.RESTART);
                listSetup();
            });
        });
    }

    private Callback<ListView<ContainerPreView>, ListCell<ContainerPreView>> customCell() {
        return new Callback<ListView<ContainerPreView>, ListCell<ContainerPreView>>() {
            @Override
            public ListCell<ContainerPreView> call(final ListView<ContainerPreView> listView) {
                return new ContainerCell();
            }
        };
    }

    private void listSetup() {
        final ObservableList<ContainerPreView> viewItems = FXCollections.observableArrayList(envController.getPreViewList());
        listView.setPlaceholder(new Label("No Docker runtime environment."));
        listView.setItems(viewItems);
        listView.setCellFactory(customCell());
        listView.setOnMouseClicked(e -> {
            if (listView.getSelectionModel().getSelectedItem() != null) {
                selected = listView.getSelectionModel().getSelectedItem();
                buttonsHandler(selected.getStatus());
            }
        });
    }

    private ImageView getBtnImg(final String name) {
        return new ImageView(
                new Image(ClassLoader.getSystemClassLoader().getResourceAsStream(name)));
    }

    private void buttonsHandler(final String status) {
        if (status.equals("Up")) {
            stop.setDisable(false);
            restart.setDisable(false);
            start.setDisable(true);
            remove.setDisable(true);
        } else {
            stop.setDisable(true);
            start.setDisable(false);
            remove.setDisable(false);
            restart.setDisable(true);
        }

    }

    private void playBackAction(final Playback action) {
            new Thread(() -> {
                try {
                    envController.playBackContainer(selected.getName(), action);
                    controller.updateEnv();
                } catch (ConnectionException | DaemonResponseException e1) {
                    Platform.runLater(() -> DialogUtils.networkErrorDialog(e1, view.getStage()));
                } 
            }).start();
    }

    private void backAction() {
        back.setOnAction(e -> {
            try {
                controller.updateEnv();
            } catch (ConnectionException | DaemonResponseException e1) {
                DialogUtils.fileErrorDialog(e1, view.getStage());
            } 
            this.getView().loadScene(AppScene.MAIN_SCENE);
        });
    }
}
