package jwhale.model;

public class Network implements Item {

    private final String networkName;
    private final String driver;

    public Network(final String name, final String driver) {
        this.networkName = name;
        this.driver = driver;
    }
    @Override
    public final String getName() {
        return networkName;
    }
    @Override
    public final String getCharacter() {
        return driver;
    }

}
