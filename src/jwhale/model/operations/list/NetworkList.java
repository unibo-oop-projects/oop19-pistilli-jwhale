package jwhale.model.operations.list;

import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
/**
 * It represents network list operation configurator. 
 */
public final class NetworkList extends AbstractListOpImpl {
    private static final String CUSTOM = "type=[custom]";
    private static final String FILTER = "filter";
    private static final String EMPTY = "";

    public NetworkList() {
        super(Method.GET, EndPoint.NETWORK);
        // TODO Auto-generated constructor stub
    }

    /**
     * Sets filter for show only user defined networks.
     * @return itself
     */
    public NetworkList showUserDefOnly() {
        getOperation().setQueryParams(FILTER, CUSTOM);
        return this;
    }
    @Override
    public void setupExecutable() {
        getOperation().setLastParam(EMPTY);
        setSetup();
    }
}
