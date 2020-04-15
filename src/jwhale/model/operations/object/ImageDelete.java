package jwhale.model.operations.object;

import jwhale.model.engine.Call;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;
/**
 * It represents list image operation configurator. 
 */
public final class ImageDelete implements ObjectOp<ImageDelete> {
    private final Operation op = new Operation(Method.DELETE, EndPoint.IMAGE);
    private boolean setup;

    @Override
    public ImageDelete setupExecutable(final String mandatoryParam) {
        op.setLastParam(mandatoryParam);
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
