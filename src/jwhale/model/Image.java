package jwhale.model;

import jwhale.model.operations.object.ObjectOp;
import jwhale.model.engine.Operation;
import jwhale.model.operations.object.ImageDelete;

public class Image implements Item {
    private final String imageName;
    private final String imageVersion;
    private final ObjectOp<ImageDelete> removerConfig = new ImageDelete();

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

    public final Operation remove() {
        return removerConfig.target(imageName)
                .configOperation();
    }

}
