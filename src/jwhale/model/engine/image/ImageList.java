package jwhale.model.engine.image;

import jwhale.model.engine.EndPoint;
import jwhale.model.engine.FunctionalCallBuilder;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;

public final class ImageList {
    private final Operation op;
    private final FunctionalCallBuilder call;
    private static final String LAST = "/json";
    /**
     * The constructor sets required request parameters.
     */
    public ImageList() {
        this.op = new Operation(Method.GET, EndPoint.IMAGE);
        call = () -> op.buildCall();
        op.setLastParam(LAST);
    }
    /**
     * Call conversion.
     * @return a Call converter.
     */
    public FunctionalCallBuilder getCall() {
        return this.call;
    }
}
