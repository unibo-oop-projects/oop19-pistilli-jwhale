package jwhale.model.engine;

import java.util.Map;
import java.util.Optional;

@FunctionalInterface
public interface FunctionalCallBuilder {
    Call<Optional<String>, Optional<Map<String, String>>> convert();
}
