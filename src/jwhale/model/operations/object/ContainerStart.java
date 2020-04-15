package jwhale.model.operations.object;

import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
/**
 * It represents play back container operation configurator. 
 */
public final class ContainerStart extends AbstractObjectOpImpl {
    public ContainerStart() {
        super(Method.POST, EndPoint.CONTAINER);
    }
    public void setOperation(final Playback operation) {
        getOperation().setLastParam(operation.toString());
        setSetup();
    }
    @Override
    public void setupExecutable(final String mandatoryParam) {
        getOperation().setPathParam("/" + mandatoryParam);
    }
}
