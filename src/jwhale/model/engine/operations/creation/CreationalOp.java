package jwhale.model.engine.operations.creation;

import jwhale.model.engine.Operation;

public interface CreationalOp<T> {

    T create(String mandatoryParam);

    Operation configOperation();
}
