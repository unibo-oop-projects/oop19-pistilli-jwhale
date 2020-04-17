package jwhale.model;

public class Volume implements Item {

    private final String volumeName;
    private final String mountPoint;

    public Volume(final String volumeName, final String mountPoint) {
        this.volumeName = volumeName;
        this.mountPoint = mountPoint;
    }
    @Override
    public final String getName() {
        return volumeName;
    }

    public final String getCharacter() {
        return mountPoint;
    }

}
