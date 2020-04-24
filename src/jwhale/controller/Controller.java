package jwhale.controller;

import java.io.IOException;
import java.util.List;
import jwhale.model.connector.ConnectionException;
import jwhale.model.connector.DaemonResponseException;

public interface Controller  {

    List<EnvPreView> getEnvsList();

    EnvController getEnvController(String envName);

    void loadEnv(String url, String port, String envName) 
            throws ConnectionException, DaemonResponseException, IOException;

    void removeEnv(String envName) throws IOException;

    String getCurrentEnvName();

    void setCurrentEnvName(String name);

    void updateEnv() throws ConnectionException, DaemonResponseException;
}
