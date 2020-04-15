package jwhale.model.operation.list;

import jwhale.model.engine.Call;

public interface ListOp<T> {

    T setupExecutable();

    Call buildCall();
}
