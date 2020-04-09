package jwhale.model.connector;

import jwhale.model.engine.Call;

/**
 * Connector interface. Represents the contract for functional 
 * entities that communicate with the API daemon.
 * @param <T> data type of path parameter and request body.
 * @param <C> data type of query parameters
 */
public interface Connector<T, C> {
    /**
     * Check daemon availability.
     * @throws ConnectionException
     * @throws DaemonResponseException
     */
    void init()throws ConnectionException, DaemonResponseException;
    /**
     * Send a request to Docker daemon.
     * 
     * @param req - request to send.
     * @throws ConnectionException 
     */
    void sendRequest(Call<T, C> req) throws ConnectionException;
    /**
     * Get response from Docker daemon.
     * @return body as string.
     */
    String getResponse();
    /**
     * Get daemon availability.
     * 
     * @return connection status, "true" if it's connected "else" otherwise.
     */
    boolean isAvailable();

}
