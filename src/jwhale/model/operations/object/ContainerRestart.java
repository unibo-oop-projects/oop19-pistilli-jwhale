package jwhale.model.operations.object;

import jwhale.model.engine.Call;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;

/**
 * It represents restart container operation configurator. 
 */
public final class ContainerRestart implements ObjectOp<ContainerRestart> {
    private static final String RESTART = "/restart";
    private boolean setup;
    private final Operation op = new Operation(Method.POST, EndPoint.CONTAINER);

    @Override
    public ContainerRestart setupExecutable(final String mandatoryParam) {
        op.setPathParam("/" + mandatoryParam);
        op.setLastParam(RESTART);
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
