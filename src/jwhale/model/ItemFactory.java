package jwhale.model;

public interface ItemFactory {

    Item imageCreate(String imageName, String imageVersion);

    Item networkCreate(String networkName, String driver);

    Item volumeCreate(String volumeName, String mountPoint);
}
