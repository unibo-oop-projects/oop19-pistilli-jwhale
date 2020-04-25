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
        final Alert alert = getErrorAlertTemplate(pStage);
        alert.setTitle("Network Error");
        alert.setHeaderText("Network Error");
        alert.setContentText(e.getMessage());
        alert.show();
    }

    public static void fileErrorDialog(final Exception e, final Stage pStage) {
        final Alert alert = getErrorAlertTemplate(pStage);
        alert.setTitle("File Error");
        alert.setHeaderText("File Error");
        alert.setContentText("data.json file may be damaged or inaccessible.");
        alert.show();
    }

    public static void successfulInspect(final Stage pStage) {
        final Alert alert = new Alert(AlertType.INFORMATION);
        alert.initOwner(pStage);
        alert.setTitle("Inspect container");
        alert.setResizable(false);
        alert.setHeaderText("Container successfull inspected");
        alert.setContentText("Inspection result file created in root folder.");
        alert.show();
    }
    private static Alert getErrorAlertTemplate(final Stage pStage) {
        final Alert alert = new Alert(AlertType.ERROR);
        alert.initModality(Modality.APPLICATION_MODAL); 
        alert.initOwner(pStage);
        alert.setResizable(false);
        final Stage window = (Stage) alert.getDialogPane().getScene().getWindow();
        window.getIcons().add(new Image(ClassLoader.getSystemClassLoader().getResourceAsStream("icon.png")));
        return alert;
    }
}
