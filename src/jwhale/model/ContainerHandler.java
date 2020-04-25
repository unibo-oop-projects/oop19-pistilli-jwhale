package jwhale.model;

import java.util.HashSet;
import java.util.Set;
import jwhale.model.connector.ConnectionException;
import jwhale.model.connector.Connector;
import jwhale.model.connector.DaemonResponseException;
import jwhale.model.engine.operations.object.Playback;

public class ContainerHandler {

    private static final int OP_CODE = 204;
    private static final int OK = 200;
    private final Connector connector;
    private final ResponseValidator containerValidator = new ResponseValidator();
    private final Set<Container> containers = new HashSet<>();

    public ContainerHandler(final Connector connector) {
        this.connector = connector;
    }

    public final Set<Container> getContainers() {
        return containers;
    }

    public final void playBackOp(final String containerName, final Playback op) throws ConnectionException, 
    DaemonResponseException {
        containerValidator.setStatusCode(OP_CODE);
        final Container container = searchContainer(containerName);
        connector.sendRequest(container.playback(op).buildCall());
        if (containerValidator.validate(connector.getResponse())) {
            updateContainerStatus(op, container);
        } else {
            throw new DaemonResponseException(String.valueOf(connector.getResponse().statusCode()));
        }
    }

    public final void removeOp(final String containerName) throws ConnectionException, 
    DaemonResponseException {
        containerValidator.setStatusCode(OP_CODE);
        final Container toRemove = searchContainer(containerName);
        connector.sendRequest(toRemove.remove().buildCall());
        if (containerValidator.validate(connector.getResponse())) {
            containers.remove(toRemove);
        } else {
            throw new DaemonResponseException(String.valueOf(connector.getResponse().statusCode()));
        }
    }

    public final void renameOp(final String containerName, final String newName) throws ConnectionException, 
    DaemonResponseException {
        containerValidator.setStatusCode(OP_CODE);
        final Container toRename = searchContainer(containerName);
        connector.sendRequest(toRename.rename(newName).buildCall());
        if (containerValidator.validate(connector.getResponse())) {
            toRename.updateName(newName);
        } else {
            throw new DaemonResponseException(String.valueOf(connector.getResponse().statusCode()));
        }
    }

    public final String inspect(final String containerName) throws ConnectionException, 
    DaemonResponseException {
        containerValidator.setStatusCode(OK);
        final Container toInspect = searchContainer(containerName);
        connector.sendRequest(toInspect.inspect().buildCall());
        if (containerValidator.validate(connector.getResponse())) {
            return connector.getResponse().body();
        } else {
            throw new DaemonResponseException(String.valueOf(connector.getResponse().statusCode()));
        }
    }

    public final void pushContainer(final Container toPush) throws ConnectionException {
        connector.sendRequest(toPush.push().buildCall());
        containers.add(toPush);
    }

    private void updateContainerStatus(final Playback op, final Container container) {
        if (op.equals(Playback.START) || op.equals(Playback.RESTART)) {
            container.updateStatus("Up");
        } else {
            container.updateStatus("Exited");
        }
    }

    private Container searchContainer(final String name) {
        return containers.stream()
                .filter(e -> e.getContainerName().equals(name))
                .findFirst()
                .get();
    }


}
