package jwhale.model.engine.operations.creation;

import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;


public abstract class AbstractCreationalOpImpl<T extends AbstractCreationalOpImpl<T>> implements CreationalOp<T> {
    private boolean setup;
    private final Operation operation;

    public AbstractCreationalOpImpl(final Method method, final EndPoint endPoint) {
        operation = new Operation(method, endPoint);
    }

    @Override
    public abstract T create(String mandatoryParam);

    @Override
    public final Operation configOperation() {
        if (!setup) {
            throw new IllegalStateException();
        }
        return operation;
    }
    protected final Operation getOperation() {
        return operation;
    }

    protected final void setSetup() {
        setup = true;
    }
}
