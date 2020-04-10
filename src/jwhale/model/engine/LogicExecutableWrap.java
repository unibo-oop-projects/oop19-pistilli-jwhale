package jwhale.model.engine;
/**
 * @param <T> data type of path parameter and request body.
 * @param <C> data type of query parameters bundle.
 */
@FunctionalInterface
public interface LogicExecutableWrap<T, C> {
    /**
     * Close a logic executable configuration object.
     * @param op operation to convert.
     * @return a Call object, suitable for connector.
     */
     Call<T, C> toCall(Executable<T, C> op); 
}
