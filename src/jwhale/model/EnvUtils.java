package jwhale.model;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import jwhale.model.entity.Container;
import jwhale.model.entity.Item;
import jwhale.model.entity.ItemFactory;
import jwhale.model.entity.ItemFactoryImpl;


public final class EnvUtils {

    private static Optional<Map<Integer, Integer>> portMapping = Optional.empty();
    private static final String DEF_NET = "bridge";
    private static final String DEF_VOLUME = "data";
    private static ItemFactory factory = new ItemFactoryImpl();

    private EnvUtils() {
    }

    public static void trackImages(final String imageResponse, final Set<Item> images) {
        final JsonArray jsonArray = new Gson().fromJson(imageResponse, JsonArray.class);
        images.clear();
        jsonArray.forEach(e -> {
            final String name = e.getAsJsonObject().get("RepoTags")
                    .getAsJsonArray()
                    .get(0)
                    .getAsString();
            final String[] out = name.split(":");
            images.add(factory.specificItemCreate(out[0], out[1], ItemType.IMAGE));
        });
    }

    public static void trackVolumes(final String volumeResponse, final Set<Item> volumes) {
        final JsonObject jsonObject = new Gson().fromJson(volumeResponse, JsonObject.class);
        volumes.clear();
        jsonObject.get("Volumes").getAsJsonArray().forEach(e -> {
            volumes.add(factory.specificItemCreate(e.getAsJsonObject().get("Name").getAsString(), 
                    e.getAsJsonObject().get("Mountpoint").getAsString(), ItemType.VOLUME));
        });
    }

    public static void trackContainers(final String containerResponse, final Set<Container> containers,
            final Set<Item> networks, final Set<Item> images, final Set<Item> volumes) {
        containers.clear();
        final JsonArray jsonArray = new Gson().fromJson(containerResponse, JsonArray.class);
        jsonArray.forEach(e -> {
            final String name = nameParser(e);
            final String image = imageNameParser(e);
            final long creationTime = creationTimeParser(e);
            final JsonArray ports = portsParser(e);
            final String status = statusParser(e);
            final String network = networkParser(e);
            final String volume = volumeParser(e);
            portMap(ports);
            containers.add(new Container.Builder(name, creationTime)
                    .setStatus(status)
                    .setPorts(portMapping)
                    .setImage(searchItem(image, images))
                    .setNetwork(searchItem(network, networks))
                    .setVolume(searchItem(volume, volumes))
                    .build());
        });
    }

    public static void trackNetworks(final String networkResponse, final Set<Item> networks) {
        final JsonArray jsonArray = new Gson().fromJson(networkResponse, JsonArray.class);
        networks.clear();
        jsonArray.forEach(e -> {
            final JsonObject obj = e.getAsJsonObject();
            networks.add(factory
                    .specificItemCreate(obj.getAsJsonObject().get("Name").getAsString(), 
                            obj.getAsJsonObject().get("Driver").getAsString(), ItemType.NETWORK));
        });
    }

    @SuppressWarnings("unchecked")
    public static <T extends Item> T searchItem(final String name, final Set<Item> set) {
        return (T) set.stream().filter(e -> e.getName().equals(name)).findFirst().get();
    }

    public static Container searchContainer(final String name, final Set<Container> containers) {
        return containers.stream().filter(e -> e.getContainerName().equals(name)).findFirst().get();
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

    private static String nameParser(final JsonElement element)  {
        return element.getAsJsonObject().get("Names").getAsJsonArray().get(0).getAsString(); 
    }

    private static String imageNameParser(final JsonElement element)  {
        return element.getAsJsonObject().get("Image").getAsString();
    }

    private static long creationTimeParser(final JsonElement element) {
        return element.getAsJsonObject().get("Created").getAsLong();
    }

    private static JsonArray portsParser(final JsonElement element) {
        return element.getAsJsonObject().get("Ports").getAsJsonArray();
    }

    private static String statusParser(final JsonElement element) {
        return element.getAsJsonObject().get("Status").getAsString();
    }

    private static String networkParser(final JsonElement element) {
        String out = element.getAsJsonObject().get("HostConfig").getAsJsonObject()
                .get("NetworkMode").getAsString();
        if (out.equals("default")) {
            out = DEF_NET;
        }
        return out;
    }
    private static String volumeParser(final JsonElement element) {
        final JsonArray j = element.getAsJsonObject().get("Mounts").getAsJsonArray();
        if (j.size() != 0) {
            return j.get(0).getAsJsonObject().get("Name").getAsString();
        } else {
            return DEF_VOLUME;
        }
    }
}
