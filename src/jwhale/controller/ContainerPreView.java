package jwhale.controller;

import java.util.Map;
import java.util.Optional;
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

    public final String getExposedPorts() {
        final Optional<Map<Integer, Integer>> ports = container.getPorts();
        final StringBuilder s = new StringBuilder();
        ports.ifPresent(e -> e.entrySet().forEach(f -> {
            s.append("Ports: " + String.valueOf(f.getKey()) + ":" + String.valueOf(f.getValue() + " "));
        }));
        return s.toString();
    }
}
