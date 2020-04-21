package jwhale.model;

import jwhale.model.connector.ConnectionException;
import jwhale.model.connector.DaemonResponseException;

public interface Model {

    void createEnv(String url, String port, String name) 
            throws ConnectionException, DaemonResponseException;

    void removeEnv(String envName);

    Environment getEnv(String envName);

}
