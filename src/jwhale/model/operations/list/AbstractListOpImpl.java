package jwhale.model.operations.list;

import jwhale.model.engine.Call;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;

public abstract class AbstractListOpImpl implements ListOp {
    private final Operation op;
    private boolean setup;

    public AbstractListOpImpl(final Method method, final EndPoint endPoint) {
        op = new Operation(method, endPoint);
    }
    @Override
    public abstract void setupExecutable();

    @Override
    public final Call buildCall() {
        if (!setup) {
            throw new IllegalStateException();
        }
        return op.buildCall();
    }
    protected final void setSetup() {
        setup = true;
    }
    protected final Operation getOperation() {
        return op;
    }
}
