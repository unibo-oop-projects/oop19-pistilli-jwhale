package jwhale.model.engine.container;

import java.util.HashMap;
import java.util.Map;
import jwhale.model.engine.Call;
import jwhale.model.engine.DaemonCall;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;
/**
 * It represents list container operation. 
 */
public class ContainerList implements Operation {

    private final Map<String, String> qParams = new HashMap<>();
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
        //Default call will shows running containers
        qParams.put(ALL, NOT_RUNNING);
    }
    /**
     * Set list policy according to container status.
     * @param p - true to list all, false to list only 
     * running containers.
     * @return - itself
     */
    public ContainerList viewAll(final boolean p) {
        if (!p) {
            qParams.replace(ALL, RUNNING);
        } else {
            qParams.replace(ALL, NOT_RUNNING);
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
        qParams.put(LIMIT, String.valueOf(num));
        return this;
    }
    @Override
    public final Call buildCall() {
        return new DaemonCall.Builder(METHOD, ENDPOINT)
                .setQueryParams(qParams)
                .build();
    }

}
