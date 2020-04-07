package jwhale.model.utils;

import jwhale.model.engine.Call;

/**
 * Connector interface. Represents the contract for functional 
 * entities that communicate with the Docker daemon. It is mandatory 
 * to instantiate the connector before calling these methods.
 */
public interface Connector {
    /*
     * Connect to Docker daemon.
     * 
     * 
     */
    void connect() throws ConnectionException, DaemonResponseException;
    /**
     * Send HTTP request to Docker daemon.
     * 
     * @param req - request to send.
     */
    void sendRequest(Call req);
    /**
     * Get connection status.
     * 
     * @return connection status, "true" if it's connected "else" otherwise.
     */
    boolean isConnected();

}
