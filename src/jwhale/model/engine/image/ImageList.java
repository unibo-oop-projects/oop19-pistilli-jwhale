package jwhale.model.engine.image;

import jwhale.model.engine.Method;
/**
 * It represents list image operation configurator. 
 */
public final class ImageList extends SimpleImageOps {
    private static final String LAST = "/json";
    /**
     * The constructor sets required request parameters.
     */
    public ImageList() {
        super(Method.GET, LAST);
    }
}
