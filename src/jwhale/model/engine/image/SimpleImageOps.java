package jwhale.model.engine.image;

import jwhale.model.engine.Configurator;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
/**
 * Represents a simple operation configurator for images.
 */
public class SimpleImageOps extends Configurator {
    /**
     * The constructor sets required request parameters.
     * @param method HTTP method.
     * @param last Last parameter.
     */
    public SimpleImageOps(final Method method, final String last) {
        super(method, EndPoint.IMAGE);
        getOperation().setLastParam(last);
    }

}
