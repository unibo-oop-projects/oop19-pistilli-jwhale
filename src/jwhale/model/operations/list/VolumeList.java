package jwhale.model.operations.list;

import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
/**
 * It represents volume list operation configurator. 
 */
public final class VolumeList extends AbstractListOpImpl {
    private static final String LAST = "";
    public VolumeList() {
        super(Method.GET, EndPoint.VOLUME);
    }
    @Override
    public void setupExecutable() {
        getOperation().setLastParam(LAST);
        setSetup();
    }

}
