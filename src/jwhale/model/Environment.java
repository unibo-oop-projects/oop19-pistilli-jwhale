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
import jwhale.model.engine.container.ContainerList;
import jwhale.model.engine.container.ContainerStart;

public class Environment {

    private final List<Container> containers = new LinkedList<>();

    public final void setup(final String url, final String port) throws ConnectionException, 
    DaemonResponseException {
        final Connector<Optional<String>, Optional<Map<String, String>>> connector = new NetworkConnector(url, port);
        connector.init();
        connector.sendRequest(new ContainerList().all(true).getCall().convert());
        connector.sendRequest(new ContainerList().all(false).getCall().convert());
        connector.sendRequest(new ContainerList().setLimit(1).getCall().convert());
        connector.sendRequest(new ContainerStart("/a313ff3f45aaee265c9b3275346fe5a76e95f40c0f10104f11575c7bd77687c1")
                .getCall().convert());
        this.trackContainers(connector.getResponse());
    }

    private void trackContainers(final String response) {
        final JsonArray jsonArray = new Gson().fromJson(response, JsonArray.class);
        jsonArray.forEach(e -> {
            containers.add(new Container(e.getAsJsonObject().get("Id").getAsString(),
            e.getAsJsonObject().get("Names").getAsJsonArray().get(0).getAsString(),
            e.getAsJsonObject().get("Created").getAsLong(),
            e.getAsJsonObject().get("State").getAsString(),
            e.getAsJsonObject().get("Status").getAsString()));
        });

    }


}
