package jwhale.model;

import java.io.IOException;
import java.util.List;

import jwhale.model.connector.ConnectionException;
import jwhale.model.connector.DaemonResponseException;

public interface Model {

    void createEnv(String url, String port, String name) 
            throws ConnectionException, DaemonResponseException, IOException;

    List<Environment> getEnvs();

    Environment getEnv(String envName);

}
