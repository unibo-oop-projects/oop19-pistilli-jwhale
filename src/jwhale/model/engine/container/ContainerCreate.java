package jwhale.model.engine.container;

import com.google.gson.JsonObject;

import jwhale.model.engine.EndPoint;
import jwhale.model.engine.FunctionalCallBuilder;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;

public class ContainerCreate {
    private final Operation op;
    private final FunctionalCallBuilder call;
    private static final String CREATE = "/create";
    private static final String NAME = "name";
    private JsonObject body = new JsonObject();

    public ContainerCreate(final String image) {
        this.op = new Operation(Method.POST, EndPoint.CONTAINER);
        call = () -> op.buildCall();
        op.setLastParam(CREATE);
        body.addProperty("Image", image);
        op.setBodyRequest(body.toString());
    }

    public final ContainerCreate setName(final String name) {
        this.op.setQueryParams(NAME, name);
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
