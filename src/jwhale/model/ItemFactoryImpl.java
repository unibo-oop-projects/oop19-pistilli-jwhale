package jwhale.model;

public class ItemFactoryImpl implements ItemFactory {

    @Override
    public final Item imageCreate(final String imageName, final String imageVersion) {
        return new Image(imageName, imageVersion);
    }

    @Override
    public final Item networkCreate(final String networkName, final String driver) {
        return new Network(networkName, driver);
    }

    @Override
    public final Item volumeCreate(final String volumeName, final String mountPoint) {
        return new Volume(volumeName, mountPoint);
    }

}
