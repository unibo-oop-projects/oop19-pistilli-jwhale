package jwhale.model.engine.network;

import com.google.gson.JsonObject;
import jwhale.model.engine.Configurator;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
/**
 * Network creation operation configurator.
 */
public final class NetworkCreate extends Configurator {
    private static final String LAST = "/create";
    private static final String NAME = "name";
    private static final String DRIVER = "driver";
    private final JsonObject bodyRequest = new JsonObject();
    /**
     * Sets mandatory parameters. 
     * @param name Network's name
     * @param driver Network's driver.
     */
    public NetworkCreate(final String name, final NetworkDriver driver) {
        super(Method.POST, EndPoint.NETWORK);
        getOperation().setLastParam(LAST);
        bodyRequest.addProperty(NAME, name);
        bodyRequest.addProperty(DRIVER, driver.toString());
        getOperation().setBodyRequest(bodyRequest.toString());
    }

}
