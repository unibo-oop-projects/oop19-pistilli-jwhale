package jwhale.model.engine.container;

import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;

/**
 * It represents list container operation. 
 */
public class ContainerList extends Operation {

    private static final Method METHOD = Method.GET;
    private static final EndPoint ENDPOINT = EndPoint.LIST_CONTAINERS;
    private static final String ALL = "all";
    private static final String RUNNING = "0";
    private static final String NOT_RUNNING = "1";
    private static final String LIMIT = "limit";
    /**
     * Public constructor. It creates a simple
     * list operation for listing all running
     * containers.
     */
    public ContainerList() {
        super(METHOD, ENDPOINT);
        this.setQueryParams(ALL, NOT_RUNNING);
    }
    /**
     * Set list policy according to container status.
     * @param p - true to list all, false to list only 
     * running containers.
     * @return - itself
     */
    public ContainerList viewAll(final boolean p) {
        if (!p) {
            this.setQueryParams(ALL, RUNNING);
        } else {
            this.setQueryParams(ALL, NOT_RUNNING);
        }
        return this;
    }
    /**
     * Return the number of most recently created containers, 
     * including non-running ones.
     * @param num - number of containers to list.
     * @return - itself
     */
    public ContainerList setLimit(final int num) {
        this.setQueryParams(LIMIT, String.valueOf(num));
        return this;
    }

}
