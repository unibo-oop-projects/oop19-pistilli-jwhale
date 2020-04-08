package jwhale.model.connector;

import jwhale.model.engine.Call;

/**
 * Connector interface. Represents the contract for functional 
 * entities that communicate with the Docker daemon. It is mandatory 
 * to instantiate the connector before calling these methods.
 */
public interface Connector {
    /**
     * Connect to Docker daemon.
     * @throws ConnectionException
     * @throws DaemonResponseException
     */
    void connect() throws ConnectionException, DaemonResponseException;
    /**
     * Send HTTP request to Docker daemon.
     * 
     * @param req - request to send.
     * @throws ConnectionException 
     */
    void sendRequest(Call req) throws ConnectionException;
    /**
     * Get response from Docker daemon.
     * @return body as string.
     */
    String getResponse();
    /**
     * Get connection status.
     * 
     * @return connection status, "true" if it's connected "else" otherwise.
     */
    boolean isConnected();

}
