package jwhale.model.operation.list;

import jwhale.model.engine.Call;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;
/**
 * It represents network list operation configurator. 
 */
public final class NetworkList implements ListOp<NetworkList> {
    private static final String CUSTOM = "type=[custom]";
    private static final String FILTER = "filter";
    private static final String EMPTY = "";
    private final Operation op = new Operation(Method.GET, EndPoint.NETWORK);
    private boolean setup;

    /**
     * Sets filter for show only user defined networks.
     * @return itself
     */
    public NetworkList showUserDefOnly() {
        op.setQueryParams(FILTER, CUSTOM);
        return this;
    }
    @Override
    public NetworkList setupExecutable() {
        op.setLastParam(EMPTY);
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
