package jwhale.model.operations.object;

import jwhale.model.engine.Call;

public interface ObjectOp<T> {

    T setupExecutable(String mandatoryParam);

    Call buildCall();

}
