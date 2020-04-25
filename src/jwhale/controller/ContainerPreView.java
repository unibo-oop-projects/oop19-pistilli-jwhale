package jwhale.controller;

import jwhale.model.Container;

public class ContainerPreView {

    private final Container container;

    public ContainerPreView(final Container container) {
        this.container = container;
    }

    public final String getName() {
        return container.getContainerName();
    }

    public final String getCreationTime() {
        return container.getCreationTime();
    }

    public final String getStatus() {
        return container.getStatus();
    }

    public final String getImage() {
        return container.getImage().getName();
    }

    public final String getImageVersion() {
        return container.getImage().getFeature();
    }

    public final String getNetwork() {
        return container.getNetwork().getName();
    }

    public final String getVolume() {
        return container.getVolume().getName();
    }
}
