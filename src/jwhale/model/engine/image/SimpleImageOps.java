package jwhale.model.engine.image;

import jwhale.model.engine.EndPoint;
import jwhale.model.engine.FunctionalCallBuilder;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;
/**
 * Represents a simple operation for images.
 */
public class SimpleImageOps {
    private final Operation op;
    private final FunctionalCallBuilder call;
    /**
     * The constructor sets required request parameters.
     * @param method HTTP method.
     * @param last Last parameter.
     */
    public SimpleImageOps(final Method method, final String last) {
        this.op = new Operation(method, EndPoint.IMAGE);
        op.setLastParam(last);
        call = () -> op.buildCall();
    }
    /**
     * Call conversion.
     * @return a Call converter.
     */
    public FunctionalCallBuilder getCall() {
        return this.call;
    }

}
