package jwhale.model.engine.container;

import jwhale.model.engine.Method;

/**
 * It represents restart container operation configurator. 
 */
public final class ContainerRestart extends ContainerRunTimeOp {
    private static final String RESTART = "/restart";
    /**
     * Get an already configured object for start a container.
     * @param containerName
     */
    public ContainerRestart(final String containerName) {
        super(containerName, RESTART, Method.POST);
    }

}
