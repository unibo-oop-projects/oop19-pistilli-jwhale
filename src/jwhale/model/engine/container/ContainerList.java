package jwhale.model.engine.container;

import jwhale.model.engine.EndPoint;
import jwhale.model.engine.FunctionalCallBuilder;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;
/**
 * It represents list container operation. 
 */
public class ContainerList {
    private final Operation op;
    private final FunctionalCallBuilder call;
    private static final String ALL_PARAM = "all";
    private static final String RUNNING = "0";
    private static final String NOT_RUNNING = "1";
    private static final String LIMIT = "limit";
    private static final String LAST = "/json";
    /**
     * Public constructor. It creates a simple
     * operation for listing all running
     * containers.
     */
    public ContainerList() {
        this.op = new Operation(Method.GET, EndPoint.CONTAINER);
        call = () -> op.buildCall();
        //Set default query parameters for this operation
        op.setQueryParams(ALL_PARAM, NOT_RUNNING);
        op.setLastParam(LAST);
    }
    /**
     * Set list policy according to container status.
     * @param p - true to list all, false to list only 
     * running containers.
     * @return - itself
     */
    public ContainerList all(final boolean p) {
        if (!p) {
            op.setQueryParams(ALL_PARAM, RUNNING);
        } else {
            op.setQueryParams(ALL_PARAM, NOT_RUNNING);
        }
        return this;
    }
    /**
     * Return the number of most recently created containers, 
     * including non running ones.
     * @param num - number of containers to list.
     * @return - itself
     */
    public ContainerList setLimit(final int num) {
        op.setQueryParams(LIMIT, String.valueOf(num));
        return this;
    }
    /**
     * Call conversion.
     * @return a Call object, suitable for connector.
     */
    public final FunctionalCallBuilder getCall() {
        return this.call;
    }
}
