package jwhale.view.controller;

import java.io.IOException;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.util.Callback;
import jwhale.controller.Controller;
import jwhale.controller.EnvPreView;
import jwhale.model.connector.ConnectionException;
import jwhale.model.connector.DaemonResponseException;
import jwhale.view.AppScene;
import jwhale.view.DialogUtils;
import jwhale.view.View;

public class MainSceneController extends SceneControllerImpl {

    @FXML
    private MenuItem addEnv;
    @FXML
    private MenuItem close;
    @FXML
    private ListView<EnvPreView> listView;
    @FXML
    private VBox vbox;
    @FXML
    private Button connect;
    @FXML
    private Button remove;
    private Controller controller;
    private View view;

    public final void initialize() {
        Platform.runLater(() -> {
            controller = this.getController();
            view = this.getView();
            listViewSetup();
            buttonsSetup();
            connectBtAction();
            removeBtAction();
            close.setOnAction(e -> {
                Platform.exit();
            });
        });
    }

    private Callback<ListView<EnvPreView>, ListCell<EnvPreView>> customCell() {
        return new Callback<ListView<EnvPreView>, ListCell<EnvPreView>>() {
            @Override
            public ListCell<EnvPreView> call(final ListView<EnvPreView> listView) {
                return new EnvCell();
            }
        };
    }

    private void buttonsSetup() {
        vbox.setSpacing(10.0);
        connect.setGraphic(new ImageView(new Image(ClassLoader.getSystemClassLoader().getResourceAsStream("connect.png"))));
        remove.setGraphic(new ImageView(new Image(ClassLoader.getSystemClassLoader().getResourceAsStream("remove.png"))));
        connect.setDisable(true);
        remove.setDisable(true);
        VBox.setMargin(connect, new Insets(10, 0, 0, 10));
        VBox.setMargin(remove, new Insets(10, 0, 10, 10));
    }

    private void connectBtAction() {
        connect.setOnAction(e -> {
            final EnvPreView selected = listView.getSelectionModel().getSelectedItem();
            new Thread(() -> {
                try {
                    cursorSwitch(Cursor.WAIT);
                    controller.loadEnv(selected.getUrl(), selected.getPort(), selected.getName());
                    cursorSwitch(Cursor.DEFAULT);
                } catch (ConnectionException | DaemonResponseException f) {
                    Platform.runLater(() -> {
                        view.getStage().getScene().setCursor(Cursor.DEFAULT);
                        DialogUtils.networkErrorDialog(f);
                    });
                } catch (IOException f) {
                    Platform.runLater(() -> {
                        view.getStage().getScene().setCursor(Cursor.DEFAULT);
                        DialogUtils.fileErrorDialog(f);
                    });
                }
            }).start();
            view.loadScene(AppScene.ENV_WORK);
        });
    }

    private void removeBtAction() {
        remove.setOnAction(e -> {
            final EnvPreView selected = listView.getSelectionModel().getSelectedItem();
            try {
                controller.removeEnv(selected.getName());
                initialize();
            } catch (IOException f) {
               DialogUtils.fileErrorDialog(f);
            }
        });
    }

    private void listViewSetup() {
        final ObservableList<EnvPreView> viewItems = FXCollections.observableArrayList(controller.getEnvsList());
        listView.setPlaceholder(new Label("No Docker runtime environment."));
        listView.setItems(viewItems);
        listView.setCellFactory(customCell());
        listView.setOnMouseClicked(e -> {
            if (listView.getSelectionModel().getSelectedItem() != null) {
                connect.setDisable(false);
                remove.setDisable(false);
            }
        });
    }

    private void cursorSwitch(final Cursor cursor) {
        Platform.runLater(() -> view.getStage().getScene().setCursor(cursor));
    }
}
