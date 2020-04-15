package jwhale.model.operations.creation;

import jwhale.model.engine.Call;

public interface CreationalOp<T> {

    T setupExecutable(String mandatoryParam);

    Call buildCall();
}
