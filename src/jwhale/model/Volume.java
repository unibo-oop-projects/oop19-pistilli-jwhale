package jwhale.model;

import jwhale.model.engine.Operation;
import jwhale.model.engine.operations.object.ObjectOp;
import jwhale.model.engine.operations.object.VolumeRemove;

public class Volume implements Item {

    private final String volumeName;
    private final String mountPoint;
    private final ObjectOp<VolumeRemove> removerConfig = new VolumeRemove();

    public Volume(final String volumeName, final String mountPoint) {
        this.volumeName = volumeName;
        this.mountPoint = mountPoint;
    }
    @Override
    public final String getName() {
        return volumeName;
    }
    @Override
    public final String getFeature() {
        return mountPoint;
    }
    @Override
    public final Operation remove() {
        return removerConfig.target(volumeName)
                .configOperation();
    }

}
