package jwhale.model.engine.container;

import jwhale.model.engine.Method;
/**
 * It represents delete container operation configurator. 
 */
public final class ContainerRemove extends ContainerRunTimeOp {
    private static final String EMPTY = "";
    /**
     * Get an already configured object for delete a container.
     * @param containerName - current name of the container.
     */
    public ContainerRemove(final String containerName) {
        super(containerName, EMPTY, Method.DELETE);
    }
}
