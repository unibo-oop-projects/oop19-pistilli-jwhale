package jwhale.model.entity;

public class ItemFactoryImpl implements ItemFactory {

    @Override
    public final Item specificImageCreate(final String imageName, final String imageVersion) {
        return new Image(imageName, imageVersion);
    }

    @Override
    public final Item latestImageCreate(final String imageName) {
        return new Image(imageName);
    }

    @Override
    public final Item defaultNetworkCreate(final String networkName) {
        return new Network(networkName);
    }
    @Override
    public final Item definedNetworkCreate(final String networkName, final String driver) {
        return new Network(networkName, driver);
    }
    @Override
    public final Item volumeCreate(final String volumeName, final String mountPoint) {
        return new Volume(volumeName, mountPoint);
    }

}
