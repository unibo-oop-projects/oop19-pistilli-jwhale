package jwhale.model.operations.list;

import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
/**
 * It represents list image operation configurator. 
 */
public final class ImageList extends AbstractListOpImpl {
    private static final String LAST = "/json";

    public ImageList() {
        super(Method.GET, EndPoint.IMAGE);
    }
    @Override
    public void setupExecutable() {
        getOperation().setLastParam(LAST);
        setSetup();
    }
}
