package jwhale.model.engine.container;

import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Executable;

import java.util.Map;
import java.util.Optional;

import jwhale.model.engine.Call;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;
/**
 * Represents a configurator for an Operation.
 */
//Concrete command
public class Command implements Executable<Optional<String>, Optional<Map<String, String>>> {
    private final Operation op;
    /**
     * It initialize operation instance with mandatory parameters.
     * @param method HTTP method
     * @param endPoint End point operation
     */
    public Command(final Method method, final EndPoint endPoint) {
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
