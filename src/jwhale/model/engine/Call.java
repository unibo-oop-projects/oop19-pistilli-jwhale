package jwhale.model.engine;

import java.util.Map;
import java.util.Optional;

/**
 * Represents the contract for objects to send to Docker daemon.
 */
public interface Call {
    /**
     * Get request's HTTP method.
     * 
     * @return method as method enum type.
     */
    Method getMethod();

    /**
     * Get request's query parameters.
     * 
     * @return Map of strings representation of query parameters.
     */
    Optional<Map<String, String>> getQueryParams();

    /**
     * Get request's path parameters.
     * 
     * @return string representation of path parameters.
     */
    Optional<String> getPathParams();

    /**
     * Get request body.
     * 
     * @return string representation of request body.
     */
    Optional<String> getRequestBody();
    /**
     * Get request's end point.
     * @return string representation of end point name.
     */
    String getEndPoint();
}
