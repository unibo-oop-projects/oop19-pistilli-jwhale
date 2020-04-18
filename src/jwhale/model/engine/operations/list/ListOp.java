package jwhale.model.engine.operations.list;

import jwhale.model.engine.Operation;

public interface ListOp<T>  {

    Operation configOperation();

    T baseSetup();
}
