package jwhale.model.engine;

/**
 * Represents the contract for objects to send to Docker daemon.
 * @param <T> type for path parameter, request body and last parameter.
 * @param <C> all query parameters.
 */
public interface Call<T, C> {
    /**
     * Get request's HTTP method.
     * 
     * @return method as method enum type.
     */
    Method getMethod();
    /**
     * Get request's query parameters.
     * 
     * @return Bundle of query parameters.
     */
    C getQueryParams();
    /**
     * Get request's path parameters.
     * 
     * @return all path parameters.
     */
    T getPathParam();
    /**
     * Get request body.
     * 
     * @return request body.
     */
    T getRequestBody();
    /**
     * Get last parameter.
     * 
     * @return last parameter.
     */
    T getLastParam();
    /**
     * Get request's end point.
     * @return string representation of end point name.
     */
    EndPoint getEndPoint();
}
