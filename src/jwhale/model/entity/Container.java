package jwhale.model.entity;

import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import jwhale.model.engine.Operation;
import jwhale.model.engine.operations.object.ContainerPlayback;
import jwhale.model.engine.operations.object.ContainerRemove;
import jwhale.model.engine.operations.object.ContainerRename;
import jwhale.model.engine.operations.object.ObjectOp;
import jwhale.model.engine.operations.object.Playback;
/**
 * It represents container entity.
 */
public final class Container {
    private String name;
    private final String creationTime;
    private String status;
    private final Optional<Map<Integer, Integer>> ports;
    private final Optional<Map<String, String>> env;
    private final Image image;
    private final Volume volume;
    private final Network network;
    private final ObjectOp<ContainerPlayback> playBackConfig;
    private final ObjectOp<ContainerRemove> removerConfig;
    private final ObjectOp<ContainerRename> renamerConfig;

    private Container(final String name, final String creationTime, final String status,
            final Optional<Map<Integer, Integer>> ports, final Optional<Map<String, String>> env,
            final Image image, final Volume volume, final Network network) {
        this.name = name.substring(1);
        this.creationTime = creationTime;
        this.status = status;
        this.ports = ports;
        this.env = env;
        this.image = image;
        this.volume = volume;
        this.network = network;
        playBackConfig = new ContainerPlayback();
        removerConfig = new ContainerRemove();
        renamerConfig = new ContainerRename();
    }

    public String getContainerName() {
        return name;
    }
    public String getCreationTime() {
        return String.valueOf(creationTime);
    }
    public String getStatus() {
        return status;
    }
    public Image getImage() {
        return image;
    }

    public Volume getVolume() {
        return volume;
    }

    public Network getNetwork() {
        return network;
    }

    public Optional<Map<String, String>> getEnv() {
        return env;
    }

    public Optional<Map<Integer, Integer>> getPorts() {
        return ports;
    }
    public void updateStatus(final String status) {
        this.status = status;
    }
    public void updateName(final String name) {
        this.name = name;
    }
    public Operation playback(final Playback operation) {
        return playBackConfig.target(name)
                .setOperation(operation)
                .configOperation();
    }

    public Operation remove() {
        return removerConfig.target(name)
                .configOperation();
    }


    public Operation rename(final String newName) {
        return renamerConfig.target(name)
                .setNewName(newName)
                .configOperation();
    }

    public static class Builder {

        private final String name;
        private String status = "Created";
        private final String creationTime;
        private Optional<Map<Integer, Integer>> ports = Optional.empty();
        private Optional<Map<String, String>> env = Optional.empty();
        private Image image;
        private Volume volume;
        private Network network;

        public Builder(final String name, final long creationTime) {
            this.name = name;
            this.creationTime = Instant.ofEpochSecond(creationTime).toString();
        }

        public final Builder setStatus(final String status) {
            this.status = status;
            return this;
        }

        public final Builder setImage(final Image imageName) {
            this.image = imageName;
            return this;
        }

        public final Builder setVolume(final Volume volumeName) {
            this.volume = volumeName;
            return this;
        }

        public final Builder setNetwork(final Network networkName) {
            this.network = networkName;
            return this;
        }

        public final Builder setEnv(final Optional<Map<String, String>> env) {
            this.env = env;
            return this;
        }

        public final Builder setPorts(final Optional<Map<Integer, Integer>> ports) {
            this.ports = ports;
            return this;
        }

        public final Container build() {
            return new Container(name, creationTime, status, ports, env, image, volume, network);
        }

    }
}
