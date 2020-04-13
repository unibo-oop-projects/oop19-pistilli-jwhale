package jwhale.model.engine.container;

import jwhale.model.engine.Configurator;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
/**
 * Represents a generic runtime operation configurator for container.
 */
public class ContainerRunTimeOp extends Configurator {
    /**
     * Public constructor. 
     * @param containerName - container name.
     * @param operation - operation last parameter.
     * @param method - HTTP method.
     */
    public ContainerRunTimeOp(final String containerName, final String operation, 
            final Method method) {
        super(method, EndPoint.CONTAINER);
        getOperation().setPathParam("/" + containerName);
        getOperation().setLastParam(operation);
    }

}
