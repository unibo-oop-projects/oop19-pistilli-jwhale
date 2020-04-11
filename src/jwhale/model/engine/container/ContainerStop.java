package jwhale.model.engine.container;
/**
 * It represents start container operation. 
 */
public final class ContainerStop extends ContainerRunTimeOp {
    private static final String STOP = "/stop";
    /**
     * Get an already configured object for stop a container.
     * @param containerName
     */
    public ContainerStop(final String containerName) {
        super(containerName, STOP);
    }

}
