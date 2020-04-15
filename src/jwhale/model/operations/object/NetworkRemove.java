package jwhale.model.operations.object;

import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
/**
 * Network remove operation configurator.
 */
public final class NetworkRemove extends AbstractObjectOpImpl {
    public NetworkRemove() {
        super(Method.DELETE, EndPoint.NETWORK);
    }
    @Override
    public void setupExecutable(final String mandatoryParam) {
        getOperation().setPathParam("/" + mandatoryParam);
        setSetup();
    }
}
