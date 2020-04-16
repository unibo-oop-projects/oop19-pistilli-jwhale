package jwhale.model.operations.list;

import jwhale.model.engine.Operation;

public interface ListOp<T>  {

    Operation configOperation();

    T baseSetup();
}
