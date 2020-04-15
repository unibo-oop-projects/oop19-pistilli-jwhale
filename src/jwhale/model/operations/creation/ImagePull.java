package jwhale.model.operations.creation;
import jwhale.model.engine.Call;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;
/**
 * Pull image operation configurator.
 */
public final class ImagePull implements CreationalOp<ImagePull> {
    private final Operation op = new Operation(Method.POST, EndPoint.IMAGE);
    private boolean setup;
    //Default tag
    private static final String DEFAULT = "latest";
    /**
     * Sets a specific image version. If not used, it will be
     * latest version.
     * @param version Imagine's version.
     * @return itself
     */
    public ImagePull setVersion(final String version) {
        op.setQueryParams("tag", version);
        return this;
    }
    @Override
    public ImagePull setupExecutable(final String mandatoryParam) {
        op.setQueryParams("fromImage", mandatoryParam);
        //Set default query parameters for this operation
        op.setQueryParams("tag", DEFAULT);
        op.setLastParam("/create");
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
