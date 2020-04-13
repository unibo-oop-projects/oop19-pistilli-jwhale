package jwhale.model.engine.container;

import jwhale.model.engine.Configurator;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
/**
 * It represents list container operation configurator. 
 */
public final class ContainerList extends Configurator {
    private static final String ALL_PARAM = "all";
    private static final String RUNNING = "0";
    private static final String NOT_RUNNING = "1";
    private static final String LIMIT = "limit";
    private static final String LAST = "/json";
    /**
     * Public constructor. It creates a simple
     * configurator listing all running
     * containers.
     */
    public ContainerList() {
        super(Method.GET, EndPoint.CONTAINER);
        //Set default query parameters for this operation
        getOperation().setQueryParams(ALL_PARAM, NOT_RUNNING);
        getOperation().setLastParam(LAST);
    }
    /**
     * Set list policy according to container status.
     * @param p true to list all, false to list only 
     * running containers.
     * @return itself
     */
    public ContainerList all(final boolean p) {
        if (!p) {
            getOperation().setQueryParams(ALL_PARAM, RUNNING);
        } else {
            getOperation().setQueryParams(ALL_PARAM, NOT_RUNNING);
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
        getOperation().setQueryParams(LIMIT, String.valueOf(num));
        return this;
    }
}
