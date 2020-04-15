package jwhale.model.operations.creation;
/**
 * Constants for network types.
 * 
 */
public enum NetworkDriver {
    /**
     * Default network driver.
     */
    BRIDGE("bridge"),
    /**
     * Host network without isolation.
     */
    HOST("host"),
    /**
     * Overlay network to connect multiple Docker daemon.
     */
    OVERLAY("overlay"),
    /**
     * Macvlan for mac address asignation to container.
     */
    MACVLAN("macvlan"),
    /**
     * None network capabilties.
     */
    NONE("none");
    private String driver;

    NetworkDriver(final String driver) {
        this.driver = driver;
    }
    /**
     * Getter for section name.
     * @return section name as String
     */
    public String toString() {
        return this.driver;
    }
}
