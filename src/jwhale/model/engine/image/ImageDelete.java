package jwhale.model.engine.image;

import jwhale.model.engine.Method;
/**
 * It represents list image operation configurator. 
 */
public final class ImageDelete extends SimpleImageOps {
    /**
     * The constructor sets required request parameters.
     * @param name Image's name
     */
    public ImageDelete(final String name) {
        super(Method.DELETE, name);
    }

}
