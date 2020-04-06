package jwhale.model.engine;

/**
 * Represents the contract for objects to send to Docker daemon.
 */
public interface Request {
    /**
     * Get request's HTTP method.
     * 
     * @return method's name.
     */
    String getMethod();

    /**
     * 
     */
}
