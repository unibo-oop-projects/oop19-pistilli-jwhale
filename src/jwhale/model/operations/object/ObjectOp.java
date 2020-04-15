package jwhale.model.operations.object;

import jwhale.model.engine.Call;

public interface ObjectOp {

    void setupExecutable(String mandatoryParam);

    Call buildCall();

}
