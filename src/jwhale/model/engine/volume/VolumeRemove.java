package jwhale.model.engine.volume;

import jwhale.model.engine.Configurator;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
/**
 * Volume remove operation configurator.
 */
public final class VolumeRemove extends Configurator {
    /**
     * Sets mandatory parameters.
     * @param volumeName Volume's name to remove
     */
    public VolumeRemove(final String volumeName) {
        super(Method.DELETE, EndPoint.VOLUME);
        getOperation().setPathParam("/" + volumeName);
    }

}
