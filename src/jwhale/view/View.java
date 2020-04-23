package jwhale.view;

import javafx.stage.Stage;

public interface View {

    void launch();

    void loadScene(AppScene scene);

    Stage getStage();

}
