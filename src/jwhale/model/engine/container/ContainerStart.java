package jwhale.model.engine.container;

import jwhale.model.engine.EndPoint;
import jwhale.model.engine.FunctionalCallBuilder;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;
/**
 * It represents start container operation. 
 */
public class ContainerStart {
    private final Operation op;
    private final FunctionalCallBuilder call;
    /**
     * Public constructor. 
     * @param id - containers'id.
     */
    public ContainerStart(final String id) {
        this.op = new Operation(Method.POST, EndPoint.START_CONTAINER);
        op.setPathParam(id);
        call = () -> op.buildCall();
    }
    /**
     * Call conversion.
     * @return a Call object, suitable for connector.
     */
    public final FunctionalCallBuilder getCall() {
        return this.call;
    }

}
