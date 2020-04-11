package jwhale.model.engine;

import java.util.Map;
import java.util.Optional;
/**
 * Functional interface used for conversion from an object 
 * that represents a configurable standard operation to a call.
 */
@FunctionalInterface
public interface FunctionalCallBuilder {
    Call<Optional<String>, Optional<Map<String, String>>> convert();
}
