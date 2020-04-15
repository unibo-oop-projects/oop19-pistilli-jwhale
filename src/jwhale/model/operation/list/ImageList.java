package jwhale.model.operation.list;

import jwhale.model.engine.Call;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;
/**
 * It represents list image operation configurator. 
 */
public final class ImageList implements ListOp<ImageList> {
    private static final String LAST = "/json";
    private final Operation op = new Operation(Method.GET, EndPoint.IMAGE);
    private boolean setup;
    @Override
    public ImageList setupExecutable() {
        op.setLastParam(LAST);
        setup = true;
        return this;
    }
    @Override
    public Call buildCall() {
        if (!setup) {
            throw new IllegalStateException("Missing setup state");
        }
        return op.buildCall();
    }
}
