package jwhale.model;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import jwhale.model.connector.ConnectionException;
import jwhale.model.connector.Connector;
import jwhale.model.connector.DaemonResponseException;
import jwhale.model.connector.NetworkConnector;
import jwhale.model.engine.container.ContainerCreate;
import jwhale.model.engine.container.ContainerList;
import jwhale.model.engine.container.ContainerRemove;
import jwhale.model.engine.container.ContainerRename;
import jwhale.model.engine.container.ContainerStart;
import jwhale.model.engine.container.ContainerStop;
import jwhale.model.engine.image.ImageCreate;

public class Environment {

    private final List<Container> containers = new LinkedList<>();

    public final void setup(final String url, final String port) throws ConnectionException, 
    DaemonResponseException {
        final Connector<Optional<String>, Optional<Map<String, String>>> connector = new NetworkConnector(url, port);
        connector.init();
//        connector.sendRequest(new ContainerList().all(true).getCall().convert());
//        connector.sendRequest(new ContainerList().all(false).getCall().convert());
//        connector.sendRequest(new ContainerList().setLimit(1).getCall().convert());
        connector.sendRequest(new ContainerStart("/nginx").getCall().convert());
        System.out.println(connector.getResponse());
        //connector.sendRequest(new ContainerRename("/test", "/nginx").getCall().convert());
        //connector.sendRequest(new ContainerRemove("/core").getCall().convert());
        //connector.sendRequest(new ContainerCreate("nginx").getCall().convert());
        connector.sendRequest(new ImageCreate("nginx").getCall().convert());
        System.out.println(connector.getResponse());
        this.trackContainers(connector.getResponse());
    }

    private void trackContainers(final String response) {
//        final JsonArray jsonArray = new Gson().fromJson(response, JsonArray.class);
//        jsonArray.forEach(e -> {
//            containers.add(new Container(e.getAsJsonObject().get("Id").getAsString(),
//            e.getAsJsonObject().get("Names").getAsJsonArray().get(0).getAsString(),
//            e.getAsJsonObject().get("Created").getAsLong(),
//            e.getAsJsonObject().get("State").getAsString(),
//            e.getAsJsonObject().get("Status").getAsString()));
//        });

    }


}
