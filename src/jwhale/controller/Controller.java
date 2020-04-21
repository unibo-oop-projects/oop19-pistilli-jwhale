package jwhale.controller;

import java.io.IOException;

import jwhale.model.connector.ConnectionException;
import jwhale.model.connector.DaemonResponseException;

public interface Controller  {

    void loadEnvs() throws DaemonResponseException, ConnectionException;

    EnvController getEnvController(String envName);

    void createEnv(String url, String port, String envName) 
            throws ConnectionException, DaemonResponseException, IOException;

    void removeEnv(String envName) throws IOException;

    String getOS();
}
