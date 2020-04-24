package jwhale.view;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.stage.Modality;
import javafx.stage.Stage;

public final class DialogUtils {

    private DialogUtils() {
    }

    public static void networkErrorDialog(final Exception e, final Stage pStage) {
        final Alert alert = getErrorAlertTemplate();
        alert.initOwner(pStage);
        alert.setTitle("Network Error");
        alert.setResizable(false);
        alert.setHeaderText("Network Error");
        alert.setContentText(e.getMessage());
        alert.show();
    }

    public static void fileErrorDialog(final Exception e, final Stage pStage) {
        final Alert alert = getErrorAlertTemplate();
        alert.initOwner(pStage);
        alert.setTitle("File Error");
        alert.setResizable(false);
        alert.setHeaderText("File Error");
        alert.setContentText("data.json file may be damaged or inaccessible.");
        alert.show();
    }

    private static Alert getErrorAlertTemplate() {
        final Alert alert = new Alert(AlertType.ERROR);
        alert.initModality(Modality.APPLICATION_MODAL); 
        final Stage window = (Stage) alert.getDialogPane().getScene().getWindow();
        window.getIcons().add(new Image(ClassLoader.getSystemClassLoader().getResourceAsStream("icon.png")));
        return alert;
    }
}
