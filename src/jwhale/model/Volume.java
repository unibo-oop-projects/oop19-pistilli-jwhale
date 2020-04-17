package jwhale.model;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Volume implements Item {

    private final String volumeName;
    private final String mountPoint;
    private final Set<Container> mounted = new HashSet<>();

    public Volume(final String volumeName, final String mountPoint) {
        this.volumeName = volumeName;
        this.mountPoint = mountPoint;
    }
    @Override
    public final String getName() {
        return volumeName;
    }

    public final String getMountPoint() {
        return mountPoint;
    }

    public final Set<Container> getContainers() {
        return Collections.unmodifiableSet(mounted);
    }

    public final void addContainer(final Container container) {
        mounted.add(container);
    }


}
