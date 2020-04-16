package jwhale.model;

import java.util.HashMap;
import java.util.Map;

import jwhale.model.engine.Operation;
import jwhale.model.operations.creation.ContainerCreate;
import jwhale.model.operations.creation.CreationalOp;
import jwhale.model.operations.object.ContainerPlayback;
import jwhale.model.operations.object.ContainerRemove;
import jwhale.model.operations.object.ContainerRename;
import jwhale.model.operations.object.ObjectOp;
import jwhale.model.operations.object.Playback;
/**
 * It represents container entity.
 */
public class Container {
    private final String name;
    private final long creationTime;
    private Map<Integer, Integer> ports = new HashMap<>();
    private Map<String, String> env = new HashMap<>();
    private final ObjectOp<ContainerPlayback> playBackConfig;
    private final CreationalOp<ContainerCreate> createConfig;
    private boolean sync;

    public Container(final String name, final long creationTime) {
        this.name = name;
        this.creationTime = creationTime;
        playBackConfig = new ContainerPlayback();
        createConfig = new ContainerCreate();
    }

    public final String getName() {
        return name;
    }
    public final String getCreationTime() {
        return String.valueOf(creationTime);
    }

    public final Operation playback(final Playback operation) {
        return playBackConfig.target(name)
                .setOperation(operation)
                .configOperation();
    }

    public final Operation remove() {
        return new ContainerRemove().target(name)
                .configOperation();
    }

    public final Operation rename(final String newName) {
        return new ContainerRename().target(name)
                .setNewName(newName)
                .configOperation();
    }

    private void remote() {
        sync = true;
    }
}
