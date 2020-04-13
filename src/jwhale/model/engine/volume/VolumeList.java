package jwhale.model.engine.volume;

import jwhale.model.engine.Configurator;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
/**
 * It represents volume list operation configurator. 
 */
public final class VolumeList extends Configurator {
    private static final String LAST = "";
    /**
     * This constructor sets mandatory parameters.
     */
    public VolumeList() {
        super(Method.GET, EndPoint.VOLUME);
        getOperation().setLastParam(LAST);
    }

}
