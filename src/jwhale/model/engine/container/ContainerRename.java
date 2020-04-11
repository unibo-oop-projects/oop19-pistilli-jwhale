package jwhale.model.engine.container;
/**
 * It represents start container operation. 
 */
public  class ContainerRename extends ContainerRunTimeOp {
    private static final String RENAME = "/rename";
    /**
     * Get an already configured object for rename a container.
     * @param containerName - current name of the container.
     * @param newName - new name for the container.
     */
    public ContainerRename(final String containerName, final String newName)  {
        super(containerName, RENAME);
        this.getOperation().setQueryParams("name", newName);
    }
}
