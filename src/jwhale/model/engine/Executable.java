package jwhale.model.engine;

/**
 * Every operation class has to implement this.
 * @param <T> data type of path parameter and request body.
 * @param <C> data type of query parameters
 */
public interface Executable<T, C> {
    /**
     * Converts from logic operation object to Call object, suitable for Connector.
     * @return Call object, ready to send to Docker daemon.
     */
    Call<T, C> buildCall();
    /** 
     * Sets query parameter.
     * @param var is the parameters name.
     * @param value is the parameters value.
     */
    void setQueryParam(String var, String value);
    /**
     * Sets path parameter.
     * @param param as string.
     */
    void setPathParam(String param);
    /**
     * Sets request body.
     * @param body string for request body.
     */
    void setBodyRequest(String body);
}
