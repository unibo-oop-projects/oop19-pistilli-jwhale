package jwhale.model;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import jwhale.model.connector.ConnectionException;
import jwhale.model.connector.Connector;
import jwhale.model.connector.DaemonResponseException;
import jwhale.model.connector.NetworkConnector;
import jwhale.model.engine.operations.creation.ImageBuild;
import jwhale.model.engine.operations.list.ContainerList;
import jwhale.model.engine.operations.list.ImageList;
import jwhale.model.engine.operations.list.NetworkList;
import jwhale.model.engine.operations.list.VolumeList;
import jwhale.model.engine.operations.object.Playback;
import jwhale.model.entity.Container;
import jwhale.model.entity.Item;
import jwhale.model.entity.ItemFactory;
import jwhale.model.entity.ItemFactoryImpl;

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
        final Set<Item> set = t.toString().equals("Network") ? networks 
                : (t.toString().equals("Image") ? images : volumes);
        final Item target = EnvUtils.searchItem(itemName, set);
        itemHandler.removeOperation(target, set);
    }

    public void createItem(final String itemName, final ItemType t) throws ConnectionException, 
    DaemonResponseException {
        final Set<Item> set = t.toString().equals("Network") ? networks : images;
        itemHandler.createOperation(itemName, t, set);
    }

    public void createItem(final String itemName, final String feature, final ItemType t) throws ConnectionException, 
    DaemonResponseException {
        final Set<Item> set = t.toString().equals("Network") ? networks 
                : (t.toString().equals("Image") ? images : volumes);
        itemHandler.createOperation(itemName, feature, t, set);
    }

    public void imageBuild(final String tag, final String archivePath) throws ConnectionException, 
    IOException {
        connector.sendRequest(new ImageBuild().create(tag).getArchive(archivePath)
                .configOperation().buildCall());
        images.add(factory.defaultItemCreate(tag, ItemType.IMAGE));
    }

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
