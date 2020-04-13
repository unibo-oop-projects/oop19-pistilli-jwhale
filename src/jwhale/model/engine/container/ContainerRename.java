package jwhale.model.engine.container;

import jwhale.model.engine.Method;

/**
 * It represents start container operation configurator. 
 */
public final class ContainerRename extends ContainerRunTimeOp {
    private static final String RENAME = "/rename";
    /**
     * Get an already configured object for rename a container.
     * @param containerName - current name of the container.
     * @param newName - new name for the container.
     */
    public ContainerRename(final String containerName, final String newName)  {
        super(containerName, RENAME, Method.POST);
        this.getOperation().setQueryParams("name", newName);
    }
}
