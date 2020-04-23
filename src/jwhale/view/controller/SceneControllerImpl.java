package jwhale.view.controller;

import jwhale.controller.Controller;
import jwhale.view.View;

public class SceneControllerImpl implements SceneController {

    private Controller controller;
    private View view;

    @Override
    public final void setController(final Controller controller) {
        this.controller = controller;
    }
    @Override
    public final void setView(final View view) {
        this.view = view;
    }

    protected final Controller getController() {
        return controller;
    }

    protected final View getView() {
        return view;
    }

}
