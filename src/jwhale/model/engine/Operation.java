package jwhale.model.engine;
/**
 * Operation interface. Every operation class has to implement this.
 */
public interface Operation {
    /**
     * Converts from operation object to Call object, suitable for Connector.
     * @return Call object, ready to send to Docker daemon.
     */
    Call buildCall();
}
