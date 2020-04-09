package jwhale.model.engine;
/**
 * Every operation class has to implement this.
 */
@FunctionalInterface
public interface Executable {
    /**
     * Converts from operation object to Call object, suitable for Connector.
     * @return Call object, ready to send to Docker daemon.
     */
    Call buildCall();
}
