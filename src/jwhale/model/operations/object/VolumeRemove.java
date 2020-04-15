package jwhale.model.operations.object;

import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
/**
 * Volume remove operation configurator.
 */
public final class VolumeRemove extends AbstractObjectOpImpl {
    public VolumeRemove() {
        super(Method.DELETE, EndPoint.VOLUME);
    }
    @Override
    public void setupExecutable(final String mandatoryParam) {
        getOperation().setPathParam("/" + mandatoryParam);
        setSetup();
    }
}
