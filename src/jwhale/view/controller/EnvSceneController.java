package jwhale.view.controller;

import java.io.IOException;
import java.io.PrintWriter;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Callback;
import jwhale.controller.ContainerPreView;
import jwhale.controller.EnvController;
import jwhale.model.connector.ConnectionException;
import jwhale.model.connector.DaemonResponseException;
import jwhale.model.engine.operations.object.Playback;
import jwhale.view.AppScene;
import jwhale.view.DialogUtils;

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
    @FXML
    private MenuItem imageItem;
    @FXML
    private MenuItem networksItem;
    @FXML
    private MenuItem volumeItem;
    @FXML
    private MenuItem inspectItem;

    private EnvController envController;

    private ContainerPreView selected;

    private String envName;

    public final void initialize() {
        Platform.runLater(() -> {
            envName = getController().getCurrentEnvName();
            envController = getController().getEnvController(envName);
            listSetup();
            backAction();
            setBtnsGraphic();
            setBtnsActions();
            inspectItem.setOnAction(e -> {
                inspect();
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
            start.setDisable(true);
            remove.setDisable(true);
            restart.setDisable(false);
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
            } catch (ConnectionException | DaemonResponseException e) {
                Platform.runLater(() -> DialogUtils.networkErrorDialog(e, getView().getStage()));
            }
            Platform.runLater(() -> listSetup());
        }).start();
    }

    private void removeAction() {
        new Thread(() -> {
            try {
                envController.removeContainer(selected.getName());
                Platform.runLater(() -> initialize());
            } catch (ConnectionException | DaemonResponseException e) {
                Platform.runLater(() -> DialogUtils.networkErrorDialog(e, getView().getStage()));
            }
            Platform.runLater(() -> listSetup());
        }).start();
    }

    private void backAction() {
        back.setOnAction(e -> {
            this.getView().loadScene(AppScene.MAIN_SCENE);
        });
    }

    private void inspect() {
        new Thread(() -> {
            try {
                final String result = envController.inspectContainer(selected.getName());
                exportInspect(selected.getName() + ".txt", result);
                Platform.runLater(() -> DialogUtils.successfulInspect(getView().getStage()));
            } catch (ConnectionException | DaemonResponseException e) {
                Platform.runLater(() -> DialogUtils.networkErrorDialog(e, getView().getStage()));
            } catch (IOException e) {
                Platform.runLater(() -> DialogUtils.fileErrorDialog(e, getView().getStage()));
            }
        }).start();
    }

    private void afterClick() {
        start.setDisable(true);
        stop.setDisable(true);
        remove.setDisable(true);
        restart.setDisable(true);
    }

    private void exportInspect(final String fileName, final String result) 
            throws IOException {
        try (PrintWriter writer = new PrintWriter(fileName, "UTF-8")) {
            writer.print(result);
            writer.close();
        }
    }

    private void setBtnsGraphic() {
        start.setGraphic(getBtnImg("start.png"));
        remove.setGraphic(getBtnImg("remove.png"));
        stop.setGraphic(getBtnImg("stop.png"));
        restart.setGraphic(getBtnImg("restart.png"));
    }

    private void setBtnsActions() {
        start.setOnAction(e -> {
            playBackAction(Playback.START);
            afterClick();
        });
        stop.setOnAction(e -> {
            playBackAction(Playback.STOP);
            afterClick();
        });
        restart.setOnAction(e -> {
            playBackAction(Playback.RESTART);
            afterClick();
        });
        remove.setOnAction(e -> {
            removeAction();
            afterClick();
        });
    }
}
