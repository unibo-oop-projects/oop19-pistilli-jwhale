package jwhale.model.entity;

import jwhale.model.engine.Operation;
import jwhale.model.engine.operations.object.ImageDelete;
import jwhale.model.engine.operations.object.ObjectOp;

public class Image implements Item {
    private final String imageName;
    private final String imageVersion;
    private static final String LATEST = "latest";
    private final ObjectOp<ImageDelete> removerConfig = new ImageDelete();

    public Image(final String imageName, final String imageVersion) {
        this.imageName = imageName;
        this.imageVersion = imageVersion;
    }
    public Image(final String imageName) {
       this.imageName = imageName;
       this.imageVersion = LATEST;
    }
    @Override
    public final String getName() {
        return imageName;
    }
    @Override
    public final String getFeature() {
        return imageVersion;
    }
    @Override
    public final Operation remove() {
        return removerConfig.target("/" + imageName + ":" + imageVersion)
                .configOperation();
    }

}
