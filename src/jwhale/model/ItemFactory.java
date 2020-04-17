package jwhale.model;

public interface ItemFactory {

    Item imageCreate(String imageName, String imageVersion);

    Item defaultNetworkCreate(String networkName);

    Item definedNetworkCreate(String networkName, String driver);

    Item volumeCreate(String volumeName, String mountPoint);
}
