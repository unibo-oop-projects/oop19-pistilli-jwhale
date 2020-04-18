package jwhale.model;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import jwhale.model.connector.ConnectionException;
import jwhale.model.connector.Connector;
import jwhale.model.connector.DaemonResponseException;
import jwhale.model.connector.NetworkConnector;
import jwhale.model.connector.OperationResponseException;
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

    private static final int OP_CODE = 204;
    private static final int LIST_CODE = 200;
    private final Set<Container> containers = new HashSet<>();
    private final Set<Item> networks = new HashSet<>();
    private final Set<Item> images = new HashSet<>();
    private final Set<Item> volumes = new HashSet<>();
    private final String defMountPoint;
    private final Connector connector;
    private final ItemFactory factory = new ItemFactoryImpl();
    private final ResponseValidator v = new ResponseValidator();


    public Environment(final String url, final String port) throws ConnectionException, 
    OperationResponseException, DaemonResponseException, IOException {
        connector = new NetworkConnector(url, port);
        connector.init();
        fetchEnv();
        this.defMountPoint = EnvUtils.searchItem("data", volumes).getFeature();
    }

    public void playBackContainer(final String containerName, final Playback op) throws ConnectionException, 
    DaemonResponseException {
        v.setStatusCode(OP_CODE);
        final Container container = EnvUtils.searchContainer(containerName, containers);
        connector.sendRequest(container.playback(op).buildCall());
        v.validate(connector.getResponse());
    }

    public void removeContainer(final String containerName) throws ConnectionException {
        final Container target = EnvUtils.searchContainer(containerName, containers);
        connector.sendRequest(target.remove().buildCall());
        containers.remove(target);
    }

    public void renameContainer(final String containerName, final String newName) throws ConnectionException, 
    DaemonResponseException {
        final Container target = EnvUtils.searchContainer(containerName, containers);
        connector.sendRequest(target.rename(newName).buildCall());
        v.setStatusCode(OP_CODE);
        v.validate(connector.getResponse());
    }

    public void removeNetwork(final String networkName) throws ConnectionException, DaemonResponseException {
        v.setStatusCode(OP_CODE);
        final Network target = EnvUtils.searchItem(networkName, networks);
        connector.sendRequest(target.remove().buildCall());
        v.validate(connector.getResponse());
        networks.remove(target);
    }

    public void removeVolume(final String volumeName) throws ConnectionException {
        final Volume target = EnvUtils.searchItem(volumeName, volumes);
        connector.sendRequest(target.remove().buildCall());
        volumes.remove(target);
    }

    public void imageDelete(final String imageName) throws ConnectionException {
        final Image target = EnvUtils.searchItem(imageName, images);
        connector.sendRequest(target.remove().buildCall());
        images.remove(target);
    }

    public void createNetwork(final String networkName) throws ConnectionException {
        connector.sendRequest(new NetworkCreate().create(networkName)
                .configOperation().buildCall());
        networks.add(factory.defaultNetworkCreate(networkName));
    }

    public void createNetwork(final String networkName, final NetworkDriver driver) throws ConnectionException {
        connector.sendRequest(new NetworkCreate().create(networkName).setDriver(driver)
                .configOperation().buildCall());
        networks.add(factory.definedNetworkCreate(networkName, driver.toString()));
    }

    public void createVolume(final String volumeName) throws ConnectionException {
        connector.sendRequest(new VolumeCreate().create(volumeName)
                .configOperation().buildCall());
        volumes.add(factory.volumeCreate(volumeName, getMountPoint(volumeName)));
    }

    public void imagePull(final String imageName) throws ConnectionException {
        connector.sendRequest(new ImagePull().create(imageName)
                .configOperation().buildCall());
        images.add(factory.latestImageCreate("imageName"));
    }

    public void imagePull(final String imageName, final String version) throws ConnectionException {
        connector.sendRequest(new ImagePull().create(imageName).setVersion(version)
                .configOperation().buildCall());
        images.add(factory.specificImageCreate(imageName, version));
    }

    public void imageBuild(final String tag, final String archivePath) throws ConnectionException, 
    IOException {
        connector.sendRequest(new ImageBuild().create(tag).getArchive(archivePath)
                .configOperation().buildCall());
        images.add(factory.latestImageCreate(tag));
    }

    private void fetchEnv() throws ConnectionException, 
    OperationResponseException, DaemonResponseException {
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

    private String getMountPoint(final String name) {
        return defMountPoint.replace("/data/", "/" + name + "/");
    }
}
