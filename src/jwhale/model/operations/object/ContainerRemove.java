package jwhale.model.operations.object;

import jwhale.model.engine.Call;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;
/**
 * It represents delete container operation configurator. 
 */
public final class ContainerRemove implements ObjectOp<ContainerRemove> {
    private static final String EMPTY = "";
    private final Operation op = new Operation(Method.DELETE, EndPoint.CONTAINER);
    private boolean setup;

    @Override
    public ContainerRemove setupExecutable(final String mandatoryParam) {
        op.setPathParam("/" + mandatoryParam);
        op.setLastParam(EMPTY);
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
