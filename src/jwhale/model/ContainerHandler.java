package jwhale.model;

import java.util.Set;

import jwhale.model.connector.ConnectionException;
import jwhale.model.connector.Connector;
import jwhale.model.connector.DaemonResponseException;
import jwhale.model.engine.operations.object.Playback;
import jwhale.model.entity.Container;

public class ContainerHandler {

    private static final int OP_CODE = 204;
    private final Connector connector;
    private final ResponseValidator v = new ResponseValidator();

    public ContainerHandler(final Connector connector) {
        this.connector = connector;
    }

    public final void playBackOperation(final Container container, final Playback op) throws ConnectionException, 
    DaemonResponseException {
        v.setStatusCode(OP_CODE);
        connector.sendRequest(container.playback(op).buildCall());
        if (v.validate(connector.getResponse())) {
            updateContainerStatus(op, container);
        } else {
            throw new DaemonResponseException(String.valueOf(connector.getResponse().statusCode()));
        }
    }

    public final void removeOperation(final Container container, final Set<Container> set) throws ConnectionException, 
    DaemonResponseException {
        v.setStatusCode(OP_CODE);
        connector.sendRequest(container.remove().buildCall());
        if (v.validate(connector.getResponse())) {
            set.remove(container);
        } else {
            throw new DaemonResponseException(String.valueOf(connector.getResponse().statusCode()));
        }
    }

    public final void renameOperation(final Container container, final String newName) throws ConnectionException, 
    DaemonResponseException {
        v.setStatusCode(OP_CODE);
        connector.sendRequest(container.rename(newName).buildCall());
        if (v.validate(connector.getResponse())) {
            container.updateName(newName);
        } else {
            throw new DaemonResponseException(String.valueOf(connector.getResponse().statusCode()));
        }
    }

    private void updateContainerStatus(final Playback op, final Container container) {
        if (op.equals(Playback.START) || op.equals(Playback.RESTART)) {
            container.updateStatus("Up");
        } else {
            container.updateStatus("Exited");
        }
    }


}
