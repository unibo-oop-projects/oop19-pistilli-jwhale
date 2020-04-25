package jwhale.view.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Optional;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextInputDialog;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Modality;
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
    @FXML
    private Button rename;

    private EnvController envController;

    private ContainerPreView selected;

    private String envName;

    private ObservableList<ContainerPreView> viewItems;

    public final void initialize() {
        Platform.runLater(() -> {
            envName = getController().getCurrentEnvName();
            envController = getController().getEnvController(envName);
            viewItems = FXCollections.observableArrayList(envController.getPreViewList());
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
        listView.setPlaceholder(new Label("No Docker containers."));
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
            rename.setDisable(false);
        } else {
            stop.setDisable(true);
            start.setDisable(false);
            remove.setDisable(false);
            restart.setDisable(true);
            rename.setDisable(false);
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
                initialize();
            } catch (ConnectionException | DaemonResponseException e) {
                Platform.runLater(() -> DialogUtils.networkErrorDialog(e, getView().getStage()));
            }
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

    private void renameAction(final String newName) {
        new Thread(() -> {
            try {
                envController.renameContainer(selected.getName(), newName);
                initialize();
            } catch (ConnectionException | DaemonResponseException e) {
                Platform.runLater(() -> DialogUtils.networkErrorDialog(e, getView().getStage()));
            } 
        }).start();
    }

    private void afterClick() {
        listView.getSelectionModel().selectFirst();
        start.setDisable(true);
        stop.setDisable(true);
        remove.setDisable(true);
        restart.setDisable(true);
        rename.setDisable(true);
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
        rename.setGraphic(getBtnImg("rename.png"));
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
        rename.setOnAction(e -> {
            final TextInputDialog input = new TextInputDialog();
            input.initModality(Modality.WINDOW_MODAL);
            input.initOwner(this.getView().getStage());
            input.setTitle("Rename Container");
            input.setHeaderText("Enter your name:");
            final Optional<String> res = input.showAndWait();
            res.ifPresent(f -> {
                renameAction(f);
            });
            afterClick();
        });
    }

}
