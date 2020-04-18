package jwhale.model.entity;

import jwhale.model.engine.Operation;
import jwhale.model.engine.operations.object.NetworkRemove;
import jwhale.model.engine.operations.object.ObjectOp;

public class Network implements Item {

    private final String networkName;
    private final String driver;
    private final ObjectOp<NetworkRemove> removerConfig = new NetworkRemove();

    public Network(final String name, final String driver) {
        this.networkName = name;
        this.driver = driver;
    }

    public Network(final String name) {
        this.networkName = name;
        driver = "bridge";
    }
    @Override
    public final String getName() {
        return networkName;
    }
    @Override
    public final String getFeature() {
        return driver;
    }

    public final Operation remove() {
        return removerConfig.target(networkName)
                .configOperation();
    }

}
