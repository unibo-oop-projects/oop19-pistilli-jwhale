package jwhale.model.engine.container;

import jwhale.model.engine.Method;

/**
 * It represents start container operation configurator. 
 */
public final class ContainerStart extends ContainerRunTimeOp {
    private static final String START = "/start";
    /**
     * Get an already configured object for start a container.
     * @param containerName - name of container to start.
     */
    public ContainerStart(final String containerName) {
        super(containerName, START, Method.POST);
    }

}
