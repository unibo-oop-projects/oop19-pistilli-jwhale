package jwhale.model;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Network implements Item {

    private final String networkName;
    private final String driver;
    private final Set<Container> containers = new HashSet<>();

    public Network(final String name, final String driver) {
        this.networkName = name;
        this.driver = driver;
    }
    @Override
    public final String getName() {
        return networkName;
    }

    public final String getNetworkDriver() {
        return driver;
    }

    public final Set<Container> getContainers() {
        return Collections.unmodifiableSet(containers);
    }

    public final void addContainer(final Container container) {
        containers.add(container);
    }

}
