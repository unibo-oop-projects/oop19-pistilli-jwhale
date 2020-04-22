package jwhale.view;

import jwhale.controller.Controller;

public interface View {

    void launch(Controller controller);

    void loadScene(AppScene scene);

}
