package jwhale.model.utils;

import jwhale.model.engine.Request;

/**
 * Connector interface. Represents the contract for functional 
 * entities that communicate with the Docker daemon. It is mandatory 
 * to instantiate the connector before calling these methods.
 */
public interface Connector {
    /*
     * Connect to Docker daemon.
     */
    void connect();

    /**
     * Send HTTP request to Docker daemon.
     * 
     * @param req - request to send.
     */
    void sendRequest(Request req);

}
