package jwhale.model.engine;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Represents a configurable operation.
 *
 */
public class Operation implements Executable<Optional<String>, Optional<Map<String, String>>> {

    private final Method method;
    private final EndPoint endPoint;
    private Optional<Map<String, String>> queryParams = Optional.empty();
    private Optional<String> pathParam = Optional.empty();
    private Optional<String> requestBody = Optional.empty();
    private Optional<String> lastParam = Optional.empty();
    /**
     * Public constructor.
     * @param method - HTTP method for operation.
     * @param endPoint - End point for operation.
     */
    public Operation(final Method method, final EndPoint endPoint) {
        this.method = method;
        this.endPoint = endPoint;
    }
    @Override
    public final void setQueryParams(final String var, final String value) {
        if (queryParams.isEmpty()) {
            this.queryParams = Optional.of(new HashMap<String, String>()); 
        } 
        this.addQuerySingle(var, value);
    }
    @Override
    public final void setPathParam(final String param) {
        this.pathParam = Optional.of(param);
    }
    @Override
    public final void setBodyRequest(final String body) {
        this.requestBody = Optional.of(body);
    }
    @Override
    public final void setLastParam(final String last) {
        this.lastParam = Optional.of(last);
    }
    @Override
    public final Call<Optional<String>, Optional<Map<String, String>>> buildCall() {
        return new DaemonCall.Builder(method, endPoint)
                .setQueryParams(queryParams)
                .setPathParams(pathParam)
                .setLastParam(lastParam)
                .setRequestBody(requestBody)
                .build();
    }
    /**
     * Add to query parameters map a key/value entry. If the map already contains
     * a key, this method updates the corresponding value.
     * @param var
     * @param value
     */
    private void addQuerySingle(final String var, final String value) {
        if (this.queryParams.get().containsKey(var)) {
            this.queryParams.get().replace(var, value);
        } else {
            this.queryParams.get().put(var, value);
        }
    }
}
