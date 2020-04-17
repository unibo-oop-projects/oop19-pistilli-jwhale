package jwhale.model;

public class Image implements Item {
    private final String imageName;
    private final String imageVersion;

    public Image(final String imageName, final String imageVersion) {
        this.imageName = imageName;
        this.imageVersion = imageVersion;
    }
    @Override
    public final String getName() {
        return imageName;
    }
    @Override
    public final String getCharacter() {
        return imageVersion;
    }

}
