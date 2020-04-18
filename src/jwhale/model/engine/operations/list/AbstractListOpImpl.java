package jwhale.model.engine.operations.list;

import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;

public abstract class AbstractListOpImpl<T extends AbstractListOpImpl<T>> implements ListOp<T> {
    private final Operation op;
    private boolean setup;

    public AbstractListOpImpl(final Method method, final EndPoint endPoint) {
        op = new Operation(method, endPoint);
    }

    @Override
    public abstract T baseSetup();

    @Override
    public final Operation configOperation() {
        if (!setup) {
            throw new IllegalStateException();
        }
        return op;
    }

    protected final void setSetup() {
        setup = true;
    }
    protected final Operation getOperation() {
        return op;
    }
}
