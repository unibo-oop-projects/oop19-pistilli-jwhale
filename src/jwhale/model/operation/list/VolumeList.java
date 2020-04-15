package jwhale.model.operation.list;
import jwhale.model.engine.Call;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;
/**
 * It represents volume list operation configurator. 
 */
public final class VolumeList implements ListOp<VolumeList>  {
    private static final String LAST = "";
    private final Operation op = new Operation(Method.GET, EndPoint.VOLUME);
    private boolean setup;
    @Override
    public VolumeList setupExecutable() {
        op.setLastParam(LAST);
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
