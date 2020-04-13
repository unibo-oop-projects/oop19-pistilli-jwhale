package jwhale.model.engine;

import java.util.Map;
import java.util.Optional;
/**
 * Represents a configurator for an Operation.
 */
//Concrete command
public class Configurator implements Configurable<Optional<String>, Optional<Map<String, String>>> {
    private final Operation op;
    /**
     * It initialize operation instance with mandatory parameters.
     * @param method HTTP method
     * @param endPoint End point operation
     */
    public Configurator(final Method method, final EndPoint endPoint) {
        this.op = new Operation(method, endPoint);
    }
    /**
     * Return operation instance for subclasses.
     * @return operation instance
     */
    protected final Operation getOperation() {
        return this.op;
    }
    @Override
    public final Call<Optional<String>, Optional<Map<String, String>>> buildCall() {
        return op.getCall();
    }

}
