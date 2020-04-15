package jwhale.model.operations.object;

import jwhale.model.engine.Call;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;

public abstract class AbstractObjectOpImpl implements ObjectOp {
    private boolean setup;
    private final Operation op;

    public AbstractObjectOpImpl(final Method method, final EndPoint endPoint) {
        op = new Operation(method, endPoint);
    }
    @Override
    public abstract void setupExecutable(String mandatoryParam);

    @Override
    public final Call buildCall() {
        if (!setup) {
            throw new IllegalStateException();
        }
        return op.buildCall();
    }

    protected final Operation getOperation() {
        return op;
    }

    protected final void setSetup() {
        setup = true;
    }
}
