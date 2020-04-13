package jwhale.model.engine.image;

import jwhale.model.engine.Configurator;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
/**
 * Pull image operation configurator.
 */
public final class ImagePull extends Configurator {
    //Default tag
    private static final String DEFAULT = "latest";
    /**
     * The constructor sets mandatory request parameters.
     * @param name Imagine's name
     */
    public ImagePull(final String name) {
        super(Method.POST, EndPoint.IMAGE);
        //Set default query parameters for this operation
        getOperation().setQueryParams("fromImage", name);
        getOperation().setQueryParams("tag", DEFAULT);
        getOperation().setLastParam("/create");
    }
    /**
     * Sets a specific image version. If not used, it will be
     * latest version.
     * @param version Imagine's version.
     * @return itself
     */
    public ImagePull setVersion(final String version) {
        getOperation().setQueryParams("tag", version);
        return this;
    }

}
