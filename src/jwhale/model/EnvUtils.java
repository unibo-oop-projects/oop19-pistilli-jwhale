package jwhale.model;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

public final class EnvUtils {

    private static Optional<Map<Integer, Integer>> portMapping = Optional.empty();

    private EnvUtils() {
    }

    public static void trackImages(final String imageResponse, final Set<Item> images) {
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

    public static void trackVolumes(final String volumeResponse, final Set<Item> volumes) {
        final JsonObject jsonObject = new Gson().fromJson(volumeResponse, JsonObject.class);
        jsonObject.get("Volumes").getAsJsonArray().forEach(e -> {
            volumes.add(new Volume(e.getAsJsonObject().get("Name").getAsString(), 
                    e.getAsJsonObject().get("Mountpoint").getAsString()));
        });
    }

    public static void trackContainers(final String containerResponse, final Set<Container> containers,
            final Set<Item> networks, final Set<Item> images, final Set<Item> volumes) {
        final JsonArray jsonArray = new Gson().fromJson(containerResponse, JsonArray.class);
        jsonArray.forEach(e -> {
            final String name = e.getAsJsonObject().get("Names").getAsJsonArray().get(0).getAsString();
            final String image = e.getAsJsonObject().get("Image").getAsString();
            final long creationTime = e.getAsJsonObject().get("Created").getAsLong();
            final JsonArray ports = e.getAsJsonObject().get("Ports").getAsJsonArray();
            final String status = e.getAsJsonObject().get("Status").getAsString();
            String network = e.getAsJsonObject().get("HostConfig").getAsJsonObject()
                    .get("NetworkMode").getAsString();
            if (network.equals("default")) {
                network = "bridge";
            }
            portMap(ports);
            containers.add(new Container.Builder(name, creationTime)
                    .setStatus(status)
                    .setPorts(portMapping)
                    .setImage(searchSet(image, images))
                    .setNetwork(searchSet(network, networks))
                    .build());
        });
    }

    public static void trackNetworks(final String networkResponse, final Set<Item> networks) {
        final JsonArray jsonArray = new Gson().fromJson(networkResponse, JsonArray.class);
        jsonArray.forEach(e -> {
            final JsonObject obj = e.getAsJsonObject();
            networks.add(new Network(obj.get("Name").getAsString(), obj.get("Driver").getAsString()));
        });
    }

    private static String optionalJsonField(final JsonObject obj, final String memberName) {
        return obj.get(memberName).getAsString();
    }

    private static void portMap(final JsonArray array) {
        if (array.size() != 0) {
            portMapping = Optional.of(new HashMap<>());
            array.forEach(f -> {
                portMapping.get().put(Integer.parseInt(optionalJsonField(f.getAsJsonObject(), 
                        "PrivatePort")), Integer.parseInt(optionalJsonField(f.getAsJsonObject(), "PublicPort")));
            });
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends Item> T searchSet(final String name, final Set<Item> set) {
       return (T) set.stream().filter(e -> e.getName().equals(name)).findFirst().get();
    }

}
