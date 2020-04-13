package jwhale.model.engine;

/**
 * Interface defining a configurator for Operation.
 * @param <T> data type of path parameter and request body.
 * @param <C> data type of query parameters
 */
@FunctionalInterface
public interface Configurable<T, C> {
    /**
     * Converts from logic operation object configurator to Call object, suitable for Connector.
     * @return Call object, ready to send to Docker daemon.
     */
    Call<T, C> buildCall();
}
