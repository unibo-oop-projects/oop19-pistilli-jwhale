package jwhale.model;

import java.util.LinkedList;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import jwhale.model.connector.ConnectionException;
import jwhale.model.connector.Connector;
import jwhale.model.connector.DaemonResponseException;
import jwhale.model.connector.NetworkConnector;
import jwhale.model.engine.Call;
import jwhale.model.engine.Executable;
import jwhale.model.engine.container.ContainerList;

public class Environment {

    private final List<Container> containers = new LinkedList<>();
    private Connector connector;

    public final void setup(final String url, final String port) throws ConnectionException, 
    DaemonResponseException {
        connector = new NetworkConnector(url, port);
        connector.init();
        connector.sendRequest(new ContainerList().viewAll(true).buildCall());
        connector.sendRequest(new ContainerList().viewAll(false).buildCall());
        connector.sendRequest(new ContainerList().setLimit(1).buildCall());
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
