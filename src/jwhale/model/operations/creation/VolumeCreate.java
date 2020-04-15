package jwhale.model.operations.creation;

import com.google.gson.JsonObject;

import jwhale.model.engine.Call;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;
/**
 * It represents volume list operation configurator. 
 */
public final class VolumeCreate implements CreationalOp<VolumeCreate> {
    private static final String LAST = "/create";
    private static final String NAME = "Name";
    private boolean setup;
    private final JsonObject bodyRequest = new JsonObject();
    private final Operation op = new Operation(Method.POST, EndPoint.VOLUME);

    @Override
    public VolumeCreate setupExecutable(final String mandatoryParam) {
        op.setLastParam(LAST);
        bodyRequest.addProperty(NAME, mandatoryParam);
        op.setBodyRequest(bodyRequest.toString());
        setup = true;
        return this;
    }
    @Override
    public Call buildCall() {
        if (!setup) {
            throw new IllegalStateException("Missing setup state");
        }
        return op.buildCall();
    }

}
