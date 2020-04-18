package jwhale.model.entity;

import jwhale.model.engine.Operation;

public interface Item {

    String getName();

    String getFeature();

    Operation remove();

}
