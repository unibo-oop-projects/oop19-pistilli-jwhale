package jwhale.model.operations.creation;

import jwhale.model.engine.Call;

public interface CreationalOp {

    void setupExecutable(String mandatoryParam);

    Call buildCall();
}
