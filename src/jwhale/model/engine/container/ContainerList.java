package jwhale.model.engine.container;
import java.util.Map;
import java.util.Optional;
import jwhale.model.engine.Call;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.LogicExecutableWrap;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;

/**
 * It represents list container operation. 
 */
public class ContainerList 
implements LogicExecutableWrap<Optional<String>, Optional<Map<String, String>>> {
    private final Operation op;
    private static final String ALL_PARAM = "all";
    private static final String RUNNING = "0";
    private static final String NOT_RUNNING = "1";
    private static final String LIMIT = "limit";
    /**
     * Public constructor. It creates a simple
     * operation for listing all running
     * containers.
     */
    public ContainerList() {
        this.op = new Operation(Method.GET, EndPoint.LIST_CONTAINERS);
        //Set default query parameters for this operation
        op.setQueryParam(ALL_PARAM, NOT_RUNNING);
    }
    /**
     * Set list policy according to container status.
     * @param p - true to list all, false to list only 
     * running containers.
     * @return - itself
     */
    public ContainerList all(final boolean p) {
        if (!p) {
            op.setQueryParam(ALL_PARAM, RUNNING);
        } else {
            op.setQueryParam(ALL_PARAM, NOT_RUNNING);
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
        op.setQueryParam(LIMIT, String.valueOf(num));
        return this;
    }

    @Override
    public final Call<Optional<String>, Optional<Map<String, String>>> toCall() {
        return op.buildCall();

    }

}
