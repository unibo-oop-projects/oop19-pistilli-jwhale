package jwhale.model.engine.network;

import jwhale.model.engine.Configurator;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
/**
 * Network remove operation configurator.
 */
public final class NetworkRemove extends Configurator {
    /**
     * Sets mandatory parameters.
     * @param networkName Network's name to remove
     */
    public NetworkRemove(final String networkName) {
        super(Method.DELETE, EndPoint.NETWORK);
        getOperation().setPathParam("/" + networkName);
    }

}
