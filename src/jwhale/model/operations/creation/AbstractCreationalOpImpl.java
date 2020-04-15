package jwhale.model.operations.creation;

import jwhale.model.engine.Call;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;

public abstract class AbstractCreationalOpImpl implements CreationalOp {
    private boolean setup;
    private final Operation operation;

    public AbstractCreationalOpImpl(final Method method, final EndPoint endPoint) {
        operation = new Operation(method, endPoint);
    }

    @Override
    public abstract void setupExecutable(String mandatoryParam);

    @Override
    public final Call buildCall() {
        if (!setup) {
            throw new IllegalStateException();
        }
        return operation.buildCall();
    }
    protected final Operation getOperation() {
        return operation;
    }

    protected final void setSetup() {
        setup = true;
    }
}
