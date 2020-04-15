package jwhale.model.operations.object;

import jwhale.model.engine.Call;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;
/**
 * It represents start container operation configurator. 
 */
public final class ContainerStart implements ObjectOp<ContainerStart> {
    private static final String START = "/start";
    private final Operation op = new Operation(Method.POST, EndPoint.CONTAINER);
    private boolean setup;

    @Override
    public ContainerStart setupExecutable(final String mandatoryParam) {
        op.setPathParam("/" + mandatoryParam);
        op.setLastParam(START);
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
