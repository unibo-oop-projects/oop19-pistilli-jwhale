package jwhale.model.engine.container;

import jwhale.model.engine.EndPoint;
import jwhale.model.engine.FunctionalCallBuilder;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;
/**
 * Represents a generic runtime operation for container.
 */
public class ContainerRunTimeOp {
    private final Operation op;
    private final FunctionalCallBuilder call;
    /**
     * Public constructor. 
     * @param containerName - container name.
     * @param operation - operation last parameter.
     * @param method - HTTP method.
     */
    public ContainerRunTimeOp(final String containerName, final String operation, 
            final Method method) {
        this.op = new Operation(method, EndPoint.CONTAINER);
        op.setPathParam(containerName);
        op.setLastParam(operation);
        call = () -> op.buildCall();
    }
    /**
     * Call conversion.
     * @return a Call converter.
     */
    public FunctionalCallBuilder getCall() {
        return this.call;
    }

    protected final Operation getOperation() {
        return this.op;
    }

}
