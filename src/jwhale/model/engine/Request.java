package jwhale.model.engine;

import java.util.Optional;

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
     * Get request's query parameters.
     * 
     * @return string representation of query parameters.
     */
    Optional<String> getQueryParams();

    /**
     * Get request's path paramteres.
     * 
     * @return string representation of path parmaters.
     */
    Optional<String> getPathParams();

    /**
     * Get request body.
     * 
     * @return string representation of request body.
     */
    Optional<String> getRequestBody();
}
