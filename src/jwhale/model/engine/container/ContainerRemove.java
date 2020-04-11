package jwhale.model.engine.container;

import jwhale.model.engine.Method;
/**
 * It represents delete container operation. 
 */
public class ContainerRemove extends ContainerRunTimeOp {
    private static final String REMOVE = "/remove";
    /**
     * Get an already configured object for delete a container.
     * @param containerName - current name of the container.
     */
    public ContainerRemove(final String containerName) {
        super(containerName, REMOVE, Method.DELETE);
    }
}
