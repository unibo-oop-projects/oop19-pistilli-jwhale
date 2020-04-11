package jwhale.model.engine.image;

import jwhale.model.engine.EndPoint;
import jwhale.model.engine.FunctionalCallBuilder;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;

public class ImagePull {
    private final Operation op;
    private final FunctionalCallBuilder call;
    //Default tag
    private static final String DEFAULT = "latest";

    public ImagePull(final String name) {
        this.op = new Operation(Method.POST, EndPoint.IMAGE);
        call = () -> op.buildCall();
        //Set default query parameters for this operation
        op.setQueryParams("fromImage", name);
        op.setQueryParams("tag", DEFAULT);
        op.setLastParam("/create");
    }
    public final ImagePull setVersion(final String version) {
        op.setQueryParams("tag", version);
        return this;
    }
    /**
     * Call conversion.
     * @return a Call converter.
     */
    public final FunctionalCallBuilder getCall() {
        return this.call;
    }

}
