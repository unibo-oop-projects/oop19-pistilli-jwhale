package jwhale.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import jwhale.model.Model;
import jwhale.model.connector.ConnectionException;
import jwhale.model.connector.DaemonResponseException;

public class ControllerImpl implements Controller {

    private static final String SAVED_PATH = "./res/data.json";
    private static final String URL = "url";
    private static final String PORT = "port";
    private static final String NAME = "name";
    private final List<EnvController> envControllers = new LinkedList<>();
    private final List<EnvPreView> loadableEnvs = new LinkedList<>();
    private final Gson parser = new Gson();
    private final String operatingSystem;
    private final Model model;
    private JsonArray savedEnvs = new JsonArray();

    public ControllerImpl(final Model model) throws IOException {
        operatingSystem = System.getProperty("os.name");
        getEnvsFromFile();
        this.model = model;
    }
    @Override
    public final List<EnvPreView> getEnvsList() {
        return Collections.unmodifiableList(loadableEnvs);
    }

    @Override
    public final EnvController getEnvController(final String envName) {
        return envControllers.stream()
                .filter(e -> e.getControllerName().equals(envName))
                .findFirst()
                .orElse(null);
    }

    @Override
    public final void loadEnv(final String url, final String port, final String name) 
            throws ConnectionException, DaemonResponseException, IOException {
        if (envControllers.stream().findFirst().filter(e -> e.getControllerName().equals(name)).isPresent()) {
            model.createEnv(url, port, name);
            envControllers.add(new EnvController(model.getEnv(name)));
            final JsonObject newEnv = new JsonObject();
            newEnv.addProperty(URL, url);
            newEnv.addProperty(PORT, port);
            newEnv.addProperty(NAME, name);
            savedEnvs.getAsJsonArray().add(newEnv);
            updateEnvsFile();
        }
    }

    @Override
    public final void removeEnv(final String envName) throws IOException {
        if (envControllers.stream().findFirst().filter(e -> e.getControllerName().equals(envName)).isPresent()) {
            model.removeEnv(envName);
            envControllers.removeIf(f -> f.getControllerName().equals(envName));
        }
        removeFromEnvsFile(envName);
        loadableEnvs.removeIf(f -> f.getName().equals(envName));
        updateEnvsFile();
    }

    @Override
    public final String getOS() {
        return operatingSystem;
    }

    private void getEnvsFromFile() throws IOException {
        final String content = Files.readString(Paths.get(SAVED_PATH));
        if (!content.isEmpty()) {
            savedEnvs = parser.fromJson(content, JsonArray.class); 
            savedEnvs.forEach(e -> {
                loadableEnvs.add(new EnvPreView(e.getAsJsonObject().get("url").getAsString(), 
                        e.getAsJsonObject().get("port").getAsString(), 
                        e.getAsJsonObject().get("name").getAsString()));
            });
        }
    }

    private void updateEnvsFile() throws IOException {
        Files.write(Paths.get(SAVED_PATH), parser.toJson(savedEnvs).getBytes());
    }

    private void removeFromEnvsFile(final String toRemoveName) {
        final JsonArray copy = savedEnvs.deepCopy();
        copy.forEach(e -> {
            if (e.getAsJsonObject().get("name").getAsString().equals(toRemoveName)) {
                savedEnvs.remove(e.getAsJsonObject());
            }
        });
    }

}
