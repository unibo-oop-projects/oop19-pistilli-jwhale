package jwhale.model;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import jwhale.model.connector.ConnectionException;
import jwhale.model.connector.DaemonResponseException;

public class ModelImpl implements Model {

    private List<Environment> envs = new LinkedList<>();

    @Override
    public final void createEnv(final String url, final String port, final String name) 
            throws ConnectionException, DaemonResponseException, IOException {
        envs.add(new Environment(url, port, name));
    }

    @Override
    public final List<Environment> getEnvs() {
       return Collections.unmodifiableList(envs);
    }

    @Override
    public final Environment getEnv(final String envName) {
        return envs.stream()
                .filter(e -> e.getEnvName().equals(envName))
                .findFirst()
                .orElse(null);
    }

}
