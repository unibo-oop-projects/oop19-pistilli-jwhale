package jwhale.model.operations.object;

import jwhale.model.engine.Call;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;

/**
 * It represents start container operation configurator. 
 */
public final class ContainerStop implements ObjectOp<ContainerStop> {
    private static final String STOP = "/stop";
    private boolean setup;
    private final Operation op = new Operation(Method.POST, EndPoint.CONTAINER);

    @Override
    public ContainerStop setupExecutable(final String mandatoryParam) {
        op.setPathParam("/" + mandatoryParam);
        op.setLastParam(STOP);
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
