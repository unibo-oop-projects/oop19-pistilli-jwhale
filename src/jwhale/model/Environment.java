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
import jwhale.model.operations.list.ContainerList;
import jwhale.model.operations.list.ImageList;
import jwhale.model.operations.list.ListOp;
import jwhale.model.operations.list.NetworkList;
import jwhale.model.operations.list.VolumeList;

public final class Environment {

    private final List<Container> containers = new LinkedList<>();
    private final List<Network> networks = new LinkedList<>();
    private final List<Image> images = new LinkedList<>();
    private final List<Volume> volumes = new LinkedList<>();
    private final Connector connector;


    public Environment(final String url, final String port) throws ConnectionException, 
    OperationResponseException, DaemonResponseException {
        connector = new NetworkConnector(url, port);
        connector.init();
        sync();
    }

    private void sync() throws ConnectionException, 
    OperationResponseException, DaemonResponseException {
        final ListOp<NetworkList> nList = new NetworkList().baseSetup();
        final ListOp<ImageList> iList = new ImageList().baseSetup();
        final ListOp<VolumeList> vList = new VolumeList().baseSetup();
        final ListOp<ContainerList> cList = new ContainerList().baseSetup();
        //Get all networks
        connector.sendRequest(nList.configOperation().buildCall());
        trackNetworks(connector.getResponse());
        //Get all images
        connector.sendRequest(iList.configOperation().buildCall());
        trackImages(connector.getResponse());
        //Get all volumes
        connector.sendRequest(vList.configOperation().buildCall());
        trackVolumes(connector.getResponse());
        //Get all containers
        connector.sendRequest(cList.configOperation().buildCall());
        trackContainers(connector.getResponse());
    }

    private void trackNetworks(final String networkResponse) {
        final JsonArray jsonArray = new Gson().fromJson(networkResponse, JsonArray.class);
        jsonArray.forEach(e -> {
            final JsonObject obj = e.getAsJsonObject();
            networks.add(new Network(obj.get("Name").getAsString(), obj.get("Driver").getAsString()));
        });
    }

    private void trackImages(final String imageResponse) {
        final JsonArray jsonArray = new Gson().fromJson(imageResponse, JsonArray.class);
        jsonArray.forEach(e -> {
            final String name = e.getAsJsonObject().get("RepoTags")
                    .getAsJsonArray()
                    .get(0)
                    .getAsString();
            final String[] out = name.split(":");
            images.add(new Image(out[0], out[1]));
        });
    }

    private void trackVolumes(final String volumeResponse) {
        final JsonObject jsonObject = new Gson().fromJson(volumeResponse, JsonObject.class);
        jsonObject.get("Volumes").getAsJsonArray().forEach(e -> {
            volumes.add(new Volume(e.getAsJsonObject().get("Name").getAsString(), 
                    e.getAsJsonObject().get("Mountpoint").getAsString()));
        });
    }

    private void trackContainers(final String containerResponse) {
        final JsonArray jsonArray = new Gson().fromJson(containerResponse, JsonArray.class);
        jsonArray.forEach(e -> System.out.println(e.getAsJsonObject().toString()));
    }
}
