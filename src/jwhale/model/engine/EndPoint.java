package jwhale.model.engine;
/**
 * API end points. It's used to perform internal logic.
 *
 */
public enum EndPoint {
    /**
     * End point for container operations.
     */
    LIST_CONTAINERS("/containers/json");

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
