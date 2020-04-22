package jwhale.view;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public final class JWhale extends Application {

    private static final Double WIDTH = 300.00;
    private static final Double HEIGHT = 275.00;

    public static void main(final String[] args) {
        launch(args);
    }

    @Override
    public void start(final Stage stage) throws Exception {
        final Parent root = FXMLLoader.load(ClassLoader.getSystemResource(AppScene.MAIN_SCENE.getScenePath()));
        final Scene scene = new Scene(root, WIDTH, HEIGHT);
        stage.setTitle("Titolo");
        stage.setScene(scene);
        stage.show();
    }
}
