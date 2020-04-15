package jwhale.model.operations.list;

import jwhale.model.engine.Call;

public interface ListOp {

    Call buildCall();

    void setupExecutable();
}
