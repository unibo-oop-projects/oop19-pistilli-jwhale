package jwhale.model.operations.object;

import jwhale.model.engine.Call;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;

/**
 * It represents start container operation configurator. 
 */
public final class ContainerRename implements ObjectOp<ContainerRename> {
    private static final String RENAME = "/rename";
    private static final String DEF_NAME = "";
    private static final String NAME = "name";
    private boolean setup;
    private final Operation op = new Operation(Method.POST, EndPoint.CONTAINER);
    @Override
    public ContainerRename setupExecutable(final String mandatoryParam) {
        op.setPathParam("/" + mandatoryParam);
        op.setQueryParams(NAME, DEF_NAME);
        op.setLastParam(RENAME);
        setup = true;
        return this;
    }
    /**
     * Sets a new name for selected container.
     * @param newName new name.
     * @return itself
     */
    public ContainerRename setNewName(final String newName) {
        op.setQueryParams(NAME, newName);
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
