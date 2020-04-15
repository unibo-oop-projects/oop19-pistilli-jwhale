package jwhale.model.operations.creation;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import jwhale.model.engine.Call;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;
/**
 * Container creation operation configurator.
 */
public final class ContainerCreate implements CreationalOp<ContainerCreate> {
    private static final String CREATE = "/create";
    private static final String NAME = "name";
    private static final String EXT_STORAGE = "volume";
    private final JsonObject body = new JsonObject();
    private final JsonArray env = new JsonArray();
    private final JsonObject exposedPorts = new JsonObject();
    private final JsonObject hostConfig = new JsonObject();
    private final Operation op = new Operation(Method.POST, EndPoint.CONTAINER);
    private boolean setup;
    private String imageName;

    @Override
    public ContainerCreate setupExecutable(final String mandatoryParam) {
        imageName = mandatoryParam;
        init();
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
     * Sets container custom name. If not used, Docker daemon will
     * assign a random name.
     * @param name Container name.
     * @return itself
     */
    public ContainerCreate setName(final String name) {
        op.setQueryParams(NAME, name);
        return this;
    }
    /**
     * Sets environment variable.
     * @param key Variable's name.
     * @param value Variable's value.
     * @return itself
     */
    public ContainerCreate setEnv(final String key, final String value) {
        body.get(CreationParam.ENV.getParam()).getAsJsonArray().add(key + "=" + value);
        updateBody();
        return this;
    }
    /**
     * Exposes local port, mapping it to one of the host.
     * @param localPort Container port
     * @param hostPort Host port
     * @param protocol Network protocol (TCP/UDP).
     * @return itself
     */
    public ContainerCreate exposePort(final String localPort, final String hostPort, 
            final String protocol) {
        body.get(CreationParam.EXP.getParam()).getAsJsonObject()
            .add(localPort, new JsonObject());
        this.getBindSection().getAsJsonObject()
            .add(localPort + "/" + protocol, getPortMap(hostPort));
        updateBody();
        return this;
    }
    /**
     * Sets Docker network mode. If not used, it will be "bridge".
     * @param network
     * @return itself
     */
    public ContainerCreate setNetwork(final String network) {
        body.get(CreationParam.HOST_CONF.getParam())
            .getAsJsonObject()
            .addProperty(CreationParam.NET_MODE.getParam(), network);
        updateBody();
        return this;
    }
    /**
     * Sets a volume.
     * @param volume Volume's name
     * @param target Container's path.
     * @return itself
     */
    public ContainerCreate setVolume(final String target, final String volume) {
        body.get(CreationParam.HOST_CONF.getParam())
        .getAsJsonObject()
        .add(CreationParam.VOLUMES.getParam(), getMountArray(target, volume));
        updateBody();
        return this;
    }
    private void init() {
        op.setLastParam(CREATE);
        body.addProperty("Image", imageName);
        body.add(CreationParam.ENV.getParam(), env);
        body.add(CreationParam.EXP.getParam(), exposedPorts);
        body.add(CreationParam.HOST_CONF.getParam(), hostConfig);
        body.get(CreationParam.HOST_CONF.getParam())
            .getAsJsonObject()
            .add(CreationParam.PORT_BIND.getParam(), new JsonObject());
        updateBody();
    }

    private JsonElement getBindSection() {
        return body.get(CreationParam.HOST_CONF.getParam())
                .getAsJsonObject().get(CreationParam.PORT_BIND.getParam());
    }
    private JsonArray getPortMap(final String hostPort) {
        final JsonArray out = new JsonArray();
        final JsonObject obj = new JsonObject();
        obj.addProperty(CreationParam.HOST_PORT.getParam(), hostPort);
        out.add(obj);
        return out;
    }
    private JsonArray getMountArray(final String target, final String volume) {
        final JsonArray out = new JsonArray();
        final JsonObject obj = new JsonObject();
        obj.addProperty(CreationParam.VOL_TARGET.getParam(), target);
        obj.addProperty(CreationParam.VOL_SOURCE.getParam(), volume);
        obj.addProperty(CreationParam.VOL_TYPE.getParam(), EXT_STORAGE);
        out.add(obj);
        return out;
    }
    private void updateBody() {
        op.setBodyRequest(body.toString());
    }

}
