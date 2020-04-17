package jwhale.model;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Image implements Item {
    private final String imageName;
    private final String imageVersion;
    private final Set<Container> derivated = new HashSet<>();

    public Image(final String imageName, final String imageVersion) {
        this.imageName = imageName;
        this.imageVersion = imageVersion;
    }
    @Override
    public final String getName() {
        return imageName;
    }

    public final String getImageVersion() {
        return imageVersion;
    }

    public final Set<Container> getContainers() {
        return Collections.unmodifiableSet(derivated);
    }

    public final void addContainer(final Container container) {
        derivated.add(container);
    }
}
