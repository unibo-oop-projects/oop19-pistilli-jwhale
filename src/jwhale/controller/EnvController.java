package jwhale.controller;

import java.io.IOException;
import java.time.Instant;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import jwhale.commons.ItemType;
import jwhale.model.Container;
import jwhale.model.ContainerHandler;
import jwhale.model.Environment;
import jwhale.model.Item;
import jwhale.model.ItemHandler;
import jwhale.model.Container.Builder;
import jwhale.model.connector.ConnectionException;
import jwhale.model.connector.DaemonResponseException;
import jwhale.model.engine.operations.object.Playback;

public class EnvController {

    private final String name;
    private final Environment env;
    private final ItemHandler itemHandler;
    private final ContainerHandler containerHandler;
    private final Builder containerBuilder;
    private final List<ContainerPreView> list = new LinkedList<>();

    public EnvController(final Environment env) {
        this.env = env;
        this.name = env.getEnvName();
        itemHandler = env.getItemHandler();
        containerHandler = env.getContainerHandler();
        containerBuilder = env.getContainerBuilder();
        containerHandler.getContainers().forEach(e -> {
            list.add(new ContainerPreView(e));
        });
    }

    public final String getControllerName() {
        return name;
    }

    public final String getUrl() {
        return env.getUrl();
    }

    public final String getPort() {
        return env.getPort();
    }
    public final Set<Container> getContainers() {
        return Collections.unmodifiableSet(containerHandler.getContainers());
    }

    public final Set<Item> getItems(final ItemType t) {
        return Collections.unmodifiableSet(itemHandler.getSet(t));
    }

    public final void playBackContainer(final String containerName, final Playback op) throws ConnectionException, 
    DaemonResponseException {
        containerHandler.playBackOp(containerName, op);
    }

    public final void removeContainer(final String containerName) throws ConnectionException, 
    DaemonResponseException {
        containerHandler.removeOp(containerName);
        list.removeIf(p -> p.getName().equals(containerName));
    }

    public final void renameContainer(final String containerName, final String newName) throws ConnectionException, 
    DaemonResponseException {
        containerHandler.renameOp(containerName, newName);
    }

    public final void removeItem(final String itemName, final ItemType t) throws ConnectionException, 
    DaemonResponseException {
        itemHandler.removeOperation(itemName, t);
    }

    public final void createItem(final String itemName, final ItemType t) throws ConnectionException, 
    DaemonResponseException {
        itemHandler.createOperation(itemName, t);
    }

    public final void createItem(final String itemName, final String feature, final ItemType t) throws ConnectionException, 
    DaemonResponseException {
        itemHandler.createOperation(itemName, feature, t);
    }

    public final String getMountPath(final String name) {
        return itemHandler.getMountPointPath(name);
    }

    public final void imageBuild(final String tag, final String archivePath) throws ConnectionException, 
    IOException, DaemonResponseException {
        itemHandler.imageBuild(tag, archivePath);
    }

    public final void setContainerName(final String containerName) {
        containerBuilder.setName(containerName);
    }

    public final void setContainerNetwork(final String networkName) {
        containerBuilder.setNetwork(networkName);
    }

    public final void setContainerImage(final String imageName) {
        containerBuilder.setImage(imageName);
    }

    public final void setContainerVolume(final String volumeName) {
        containerBuilder.setVolume(volumeName);
    }

    public final void exposeContainerPort(final Integer publicPort, final Integer privatePort) {
        containerBuilder.addPorts(privatePort, publicPort);
    }

    public final void pushContainer() throws ConnectionException {
        containerBuilder.setCreationTime(String.valueOf(Instant.now().getEpochSecond()));
        containerHandler.pushContainer(containerBuilder.build());
        env.cleanBuilder();
    }

    public final String inspectContainer(final String containerName) throws ConnectionException, 
    DaemonResponseException {
        return containerHandler.inspect(containerName);
    }

    public final List<String> getItemsAsList(final ItemType type) {
        return itemHandler.getSet(type)
                .stream()
                .map(f -> f.getName())
                .collect(Collectors.toList());
    }

    public final List<ContainerPreView> getPreViewList() {
        return list;
    }
}
