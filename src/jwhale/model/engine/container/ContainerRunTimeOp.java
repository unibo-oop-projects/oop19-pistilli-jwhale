package jwhale.model.engine.container;

import jwhale.model.engine.EndPoint;
import jwhale.model.engine.FunctionalCallBuilder;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;

public class ContainerRunTimeOp {
    private final Operation op;
    private final FunctionalCallBuilder call;
    /**
     * Public constructor. 
     * @param containerName - container name.
     * @param operation - operation last parameter.
     */
    public ContainerRunTimeOp(final String containerName, final String operation) {
        this.op = new Operation(Method.POST, EndPoint.CONTAINER);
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
