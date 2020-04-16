package jwhale.model;

import java.util.LinkedList;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import jwhale.model.connector.ConnectionException;
import jwhale.model.connector.Connector;
import jwhale.model.connector.DaemonResponseException;
import jwhale.model.connector.NetworkConnector;
import jwhale.model.connector.OperationResponseException;
import jwhale.model.engine.Operation;
import jwhale.model.operations.list.ImageList;
import jwhale.model.operations.list.ListOp;
import jwhale.model.operations.list.NetworkList;
import jwhale.model.operations.list.VolumeList;

public class Environment {

    private final List<Container> containers = new LinkedList<>();
    private final List<Network> networks = new LinkedList<>();
    private final List<Image> images = new LinkedList<>();
    private final List<Volume> volumes = new LinkedList<>();
    private final Connector connector;


    public Environment(final String url, final String port) {
        connector = new NetworkConnector(url, port);
    }

    public final void listEntities() throws ConnectionException, 
    OperationResponseException, DaemonResponseException {
        connector.init();
        //Get all networks
        final ListOp<NetworkList> nList = new NetworkList().baseSetup();
        connector.sendRequest(nList.configOperation().buildCall());
        trackNetworks(connector.getResponse());
        //Get all images
        final ListOp<ImageList> iList = new ImageList().baseSetup();
        connector.sendRequest(iList.configOperation().buildCall());
        trackImages(connector.getResponse());
        //Get all volumes
        final ListOp<VolumeList> vList = new VolumeList().baseSetup();
        connector.sendRequest(vList.configOperation().buildCall());
        trackVolumes(connector.getResponse());
        volumes.forEach(e -> System.out.println(e.getVolumeName() + " -> " + e.getMountPoint()));
    }

    private void trackNetworks(final String response) {
        final JsonArray jsonArray = new Gson().fromJson(response, JsonArray.class);
        jsonArray.forEach(e -> {
            final JsonObject obj = e.getAsJsonObject();
            networks.add(new Network(obj.get("Name").getAsString(), obj.get("Driver").getAsString()));
        });
    }

    private void trackImages(final String response) {
        final JsonArray jsonArray = new Gson().fromJson(response, JsonArray.class);
        jsonArray.forEach(e -> {
            final String name = e.getAsJsonObject().get("RepoTags")
                    .getAsJsonArray()
                    .get(0)
                    .getAsString();
            final String[] out = name.split(":");
            images.add(new Image(out[0], out[1]));
        });
    }

    private void trackVolumes(final String response) {
        final JsonObject jsonObject = new Gson().fromJson(response, JsonObject.class);
        jsonObject.get("Volumes").getAsJsonArray().forEach(e -> {
            volumes.add(new Volume(e.getAsJsonObject().get("Name").getAsString(), 
                    e.getAsJsonObject().get("Mountpoint").getAsString()));
        });
    }

    public final void conteinerOperation(final Operation op) throws ConnectionException {
        connector.sendRequest(op.buildCall());
    }


}
