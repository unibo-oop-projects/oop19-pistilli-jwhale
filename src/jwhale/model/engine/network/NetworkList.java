package jwhale.model.engine.network;

import jwhale.model.engine.Configurator;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
/**
 * It represents network image operation configurator. 
 */
public class NetworkList extends Configurator {
    private static final String CUSTOM = "type=[custom]";
    private static final String FILTER = "filter";
    private static final String EMPTY = "";
    /**
     * This constructor sets mandatory parameters.
     */
    public NetworkList() {
        super(Method.GET, EndPoint.NETWORK);
        getOperation().setLastParam(EMPTY);
    }
    /**
     * Sets filter for show only user defined networks.
     * @return itself
     */
    public final NetworkList showUserDefOnly() {
        getOperation().setQueryParams(FILTER, CUSTOM);
        return this;
    }
}
