package jwhale.model.engine.operations.object;

import jwhale.model.engine.Operation;

public interface ObjectOp<T> {

    T target(String mandatoryParam);

    Operation configOperation();

}
