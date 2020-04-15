package jwhale.model.operations.creation;

import com.google.gson.JsonObject;

import jwhale.model.engine.Call;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;
/**
 * Network creation operation configurator.
 */
public final class NetworkCreate implements CreationalOp<NetworkCreate> {
    private static final String LAST = "/create";
    private static final String NAME = "name";
    private static final String DRIVER = "driver";
    private boolean setup;
    private final JsonObject bodyRequest = new JsonObject();
    private final Operation op = new Operation(Method.POST, EndPoint.NETWORK);

    @Override
    public NetworkCreate setupExecutable(final String mandatoryParam) {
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
    /**
     * Sets network driver. If not used network will have "bridge" driver.
     * @param driver
     * @return itself
     */
    public NetworkCreate setDriver(final NetworkDriver driver) {
        bodyRequest.addProperty(DRIVER, driver.toString());
        return this;
    }
}
