package jwhale.model.engine.image;

import jwhale.model.engine.EndPoint;
import jwhale.model.engine.FunctionalCallBuilder;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;

public class ImageCreate {
    private final Operation op;
    private final FunctionalCallBuilder call;

    public ImageCreate(final String name) {
        this.op = new Operation(Method.POST, EndPoint.IMAGE);
        call = () -> op.buildCall();
        //Set default query parameters for this operation
        op.setQueryParams("fromImage", "alpine");
        op.setQueryParams("tag", "3.11.5");
        op.setLastParam("/create");
    }
    /**
     * Call conversion.
     * @return a Call converter.
     */
    public final FunctionalCallBuilder getCall() {
        return this.call;
    }


}
