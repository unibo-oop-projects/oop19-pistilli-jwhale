package jwhale.model;

import java.util.HashSet;
import java.util.Set;
import jwhale.model.connector.ConnectionException;
import jwhale.model.connector.Connector;
import jwhale.model.connector.DaemonResponseException;
import jwhale.model.connector.NetworkConnector;
import jwhale.model.connector.OperationResponseException;
import jwhale.model.operations.list.ContainerList;
import jwhale.model.operations.list.ImageList;
import jwhale.model.operations.list.ListOp;
import jwhale.model.operations.list.NetworkList;
import jwhale.model.operations.list.VolumeList;
import jwhale.model.operations.object.Playback;

public final class Environment {

    private final Set<Container> containers = new HashSet<>();
    private final Set<Item> networks = new HashSet<>();
    private final Set<Item> images = new HashSet<>();
    private final Set<Item> volumes = new HashSet<>();
    private final Connector connector;


    public Environment(final String url, final String port) throws ConnectionException, 
    OperationResponseException, DaemonResponseException {
        connector = new NetworkConnector(url, port);
        connector.init();
        fetchEnv();
        imageDelete("ubuntu");
        images.forEach(e -> System.out.println(e.getName()));
    }

    public void playBackContainer(final String containerName, final Playback op) throws ConnectionException {
        final Container container = EnvUtils.searchContainer(containerName, containers);
        connector.sendRequest(container.playback(op).buildCall());
    }

    public void removeContainer(final String containerName) throws ConnectionException {
        final Container target = EnvUtils.searchContainer(containerName, containers);
        connector.sendRequest(target.remove().buildCall());
        containers.remove(target);
    }

    public void renameContainer(final String containerName, final String newName) throws ConnectionException {
        final Container target = EnvUtils.searchContainer(containerName, containers);
        connector.sendRequest(target.rename(newName).buildCall());
    }

    public void removeNetwork(final String networkName) throws ConnectionException {
        final Network target = EnvUtils.searchItem(networkName, networks);
        connector.sendRequest(target.remove().buildCall());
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

    private void fetchEnv() throws ConnectionException, 
    OperationResponseException, DaemonResponseException {
        final ListOp<NetworkList> nList = new NetworkList().baseSetup();
        final ListOp<ImageList> iList = new ImageList().baseSetup();
        final ListOp<VolumeList> vList = new VolumeList().baseSetup();
        final ListOp<ContainerList> cList = new ContainerList().baseSetup();
        //Get all networks
        connector.sendRequest(nList.configOperation().buildCall());
        EnvUtils.trackNetworks(connector.getResponse(), networks);
        //Get all images
        connector.sendRequest(iList.configOperation().buildCall());
        EnvUtils.trackImages(connector.getResponse(), images);
        //Get all volumes
        connector.sendRequest(vList.configOperation().buildCall());
        EnvUtils.trackVolumes(connector.getResponse(), volumes);
        //Get all containers
        connector.sendRequest(cList.configOperation().buildCall());
        EnvUtils.trackContainers(connector.getResponse(), containers, networks, images, volumes);
    }
}
