package jwhale.model.engine;
/**
 * API end points. It's used to perform internal logic.
 *
 */
public enum EndPoint {
    /**
     * End point for container list operation.
     */
    LIST_CONTAINERS("/containers/json"),
    /**
     * End Point for container start operation. Substring "PATH" has to be setted.
     */
    START_CONTAINER("/containers/PATH/start");
    private String endPoint;

    EndPoint(final String endPoint) {
        this.endPoint = endPoint;
    }
    /**
     * End point format according to API docs.
     * 
     * @return End point as string.
     */
    public String getURI() {
        return this.endPoint;
    }
}
