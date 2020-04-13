package jwhale.model.engine.container;

import jwhale.model.engine.Method;

/**
 * It represents start container operation configurator. 
 */
public final class ContainerStop extends ContainerRunTimeOp {
    private static final String STOP = "/stop";
    /**
     * Get an already configured object for stop a container.
     * @param containerName
     */
    public ContainerStop(final String containerName) {
        super(containerName, STOP, Method.POST);
    }

}
