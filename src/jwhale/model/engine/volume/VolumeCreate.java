package jwhale.model.engine.volume;

import com.google.gson.JsonObject;

import jwhale.model.engine.Configurator;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
/**
 * It represents volume list operation configurator. 
 */
public final class VolumeCreate extends Configurator {
    private static final String LAST = "/create";
    private static final String NAME = "Name";
    private final JsonObject bodyRequest = new JsonObject();
    /**
     * This constructor sets mandatory parameters.
     * @param volumeName Volume's name
     */
    public VolumeCreate(final String volumeName) {
        super(Method.POST, EndPoint.VOLUME);
        getOperation().setLastParam(LAST);
        bodyRequest.addProperty(NAME, volumeName);
        getOperation().setBodyRequest(bodyRequest.toString());
    }

}
