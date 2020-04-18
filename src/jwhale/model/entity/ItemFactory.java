package jwhale.model.entity;

public interface ItemFactory {

    Item specificImageCreate(String imageName, String imageVersion);

    Item latestImageCreate(String imageName);

    Item defaultNetworkCreate(String networkName);

    Item definedNetworkCreate(String networkName, String driver);

    Item volumeCreate(String volumeName, String mountPoint);
}
