package jwhale.model.connector;

/**
 * Checked exception, this is thrown when a request fails.
 * 
 */
public class OperationResponseException extends Exception {

    /**
     * Generated serial version.
     */
    private static final long serialVersionUID = -5543148532007707573L;
    /**
     * Error message.
     */
    private static final String MSG = "Unexpected HTTP status code: ";

    public OperationResponseException(final String s) {
        super(MSG + s);
    }

}
