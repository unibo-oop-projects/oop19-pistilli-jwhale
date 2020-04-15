package jwhale.model.operations.object;

import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
/**
 * It represents list image operation configurator. 
 */
public final class ImageDelete extends AbstractObjectOpImpl {

    public ImageDelete() {
        super(Method.DELETE, EndPoint.IMAGE);
    }

    @Override
    public void setupExecutable(final String mandatoryParam) {
        getOperation().setLastParam(mandatoryParam);
        setSetup();
    }
}
