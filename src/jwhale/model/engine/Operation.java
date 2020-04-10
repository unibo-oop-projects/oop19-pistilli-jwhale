package jwhale.model.engine;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class Operation implements Executable<Optional<String>, Optional<Map<String, String>>> {

    private final Method method;
    private final EndPoint endPoint;
    private Optional<Map<String, String>> queryParams = Optional.empty();
    private Optional<String> pathParam = Optional.empty();
    private Optional<String> requestBody = Optional.empty();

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
    public final Call<Optional<String>, Optional<Map<String, String>>> buildCall() {
        return new DaemonCall.Builder(method, endPoint)
                .setQueryParams(queryParams)
                .setPathParams(pathParam)
                .setRequestBody(requestBody)
                .build();
    }

    private void addQuerySingle(final String var, final String value) {
        if (this.queryParams.get().containsKey(var)) {
            this.queryParams.get().replace(var, value);
        } else {
            this.queryParams.get().put(var, value);
        }
    }


}
