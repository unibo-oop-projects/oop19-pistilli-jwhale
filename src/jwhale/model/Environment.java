package jwhale.model;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import jwhale.model.connector.ConnectionException;
import jwhale.model.connector.Connector;
import jwhale.model.connector.DaemonResponseException;
import jwhale.model.connector.NetworkConnector;
import jwhale.model.engine.operations.creation.ImageBuild;
import jwhale.model.engine.operations.creation.ImagePull;
import jwhale.model.engine.operations.creation.NetworkCreate;
import jwhale.model.engine.operations.creation.VolumeCreate;
import jwhale.model.engine.operations.list.ContainerList;
import jwhale.model.engine.operations.list.ImageList;
import jwhale.model.engine.operations.list.NetworkList;
import jwhale.model.engine.operations.list.VolumeList;
import jwhale.model.engine.operations.object.Playback;
import jwhale.model.entity.Container;
import jwhale.model.entity.Image;
import jwhale.model.entity.Item;
import jwhale.model.entity.ItemFactory;
import jwhale.model.entity.ItemFactoryImpl;
import jwhale.model.entity.Network;
import jwhale.model.entity.NetworkDriver;
import jwhale.model.entity.Volume;

public final class Environment {
    private static final int LIST_CODE = 200;
    private final Set<Container> containers = new HashSet<>();
    private final Set<Item> networks = new HashSet<>();
    private final Set<Item> images = new HashSet<>();
    private final Set<Item> volumes = new HashSet<>();
    private final Connector connector;
    private final ContainerHandler containerHandler;
    private final ItemHandler itemHandler;
    private final ItemFactory factory = new ItemFactoryImpl();
    private final ResponseValidator v = new ResponseValidator();


    public Environment(final String url, final String port) throws ConnectionException, 
    DaemonResponseException, IOException {
        connector = new NetworkConnector(url, port);
        connector.init();
        fetchEnv();
        containerHandler = new ContainerHandler(connector);
        itemHandler = new ItemHandler(connector);
        itemHandler.setDefMountPoint(EnvUtils.searchItem("data", volumes).getFeature());
    }

    public void playBackContainer(final String containerName, final Playback op) throws ConnectionException, 
    DaemonResponseException {
        final Container container = EnvUtils.searchContainer(containerName, containers);
        containerHandler.playBackOperation(container, op);
    }

    public void removeContainer(final String containerName) throws ConnectionException, 
    DaemonResponseException {
        final Container target = EnvUtils.searchContainer(containerName, containers);
        containerHandler.removeOperation(target, containers);
    }

    public void renameContainer(final String containerName, final String newName) throws ConnectionException, 
    DaemonResponseException {
        final Container target = EnvUtils.searchContainer(containerName, containers);
        containerHandler.renameOperation(target, newName);
    }

    public void removeItem(final String itemName, final ItemType t) throws ConnectionException, 
    DaemonResponseException {
        Set<Item> set = t.toString().equals("Network") ? networks : (t.toString().equals("Image") ? images : volumes);
        final Item target = EnvUtils.searchItem(itemName, set);
        itemHandler.removeOperation(target, set);
    }

    public void createItem(final String itemName, final ItemType t) throws ConnectionException, 
    DaemonResponseException {
        Set<Item> set = t.toString().equals("Network") ? networks : (t.toString().equals("Image") ? images : volumes);
        itemHandler.createOperation(itemName, t, set);
    }
//
//    public void createNetwork(final String networkName, final NetworkDriver driver) throws ConnectionException {
//        connector.sendRequest(new NetworkCreate().create(networkName).setDriver(driver)
//                .configOperation().buildCall());
//        networks.add(factory.definedNetworkCreate(networkName, driver.toString()));
//    }
//
//    public void createVolume(final String volumeName) throws ConnectionException {
//        connector.sendRequest(new VolumeCreate().create(volumeName)
//                .configOperation().buildCall());
//        volumes.add(factory.volumeCreate(volumeName, getMountPoint(volumeName)));
//    }
//
//    public void imagePull(final String imageName) throws ConnectionException {
//        connector.sendRequest(new ImagePull().create(imageName)
//                .configOperation().buildCall());
//        images.add(factory.latestImageCreate("imageName"));
//    }
//
//    public void imagePull(final String imageName, final String version) throws ConnectionException {
//        connector.sendRequest(new ImagePull().create(imageName).setVersion(version)
//                .configOperation().buildCall());
//        images.add(factory.specificImageCreate(imageName, version));
//    }
//
//    public void imageBuild(final String tag, final String archivePath) throws ConnectionException, 
//    IOException {
//        connector.sendRequest(new ImageBuild().create(tag).getArchive(archivePath)
//                .configOperation().buildCall());
//        images.add(factory.latestImageCreate(tag));
//    }

    private void fetchEnv() throws ConnectionException, DaemonResponseException {
        v.setStatusCode(LIST_CODE);
        //Get all networks
        connector.sendRequest(new NetworkList().baseSetup().configOperation().buildCall());
        v.validate(connector.getResponse());
        EnvUtils.trackNetworks(connector.getResponse().body(), networks);
        //Get all images
        connector.sendRequest(new ImageList().baseSetup().configOperation().buildCall());
        v.validate(connector.getResponse());
        EnvUtils.trackImages(connector.getResponse().body(), images);
        //Get all volumes
        connector.sendRequest(new VolumeList().baseSetup().configOperation().buildCall());
        v.validate(connector.getResponse());
        EnvUtils.trackVolumes(connector.getResponse().body(), volumes);
        //Get all containers
        connector.sendRequest(new ContainerList().baseSetup().configOperation().buildCall());
        v.validate(connector.getResponse());
        EnvUtils.trackContainers(connector.getResponse().body(), containers, networks, images, volumes);
    }
}
