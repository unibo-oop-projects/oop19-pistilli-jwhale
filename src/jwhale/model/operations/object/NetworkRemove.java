package jwhale.model.operations.object;

import jwhale.model.engine.Call;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;
/**
 * Network remove operation configurator.
 */
public final class NetworkRemove implements ObjectOp<NetworkRemove> {
    private final Operation op = new Operation(Method.DELETE, EndPoint.NETWORK);
    private boolean setup;
    @Override
    public NetworkRemove setupExecutable(final String mandatoryParam) {
        op.setPathParam("/" + mandatoryParam);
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
