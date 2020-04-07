package jwhale.model.utils;

public class DaemonResponseException extends Exception {

    /**
     * Generated serial version.
     */
    private static final long serialVersionUID = -5543148532007707573L;
    /**
     * Error message.
     */
    private static final String MSG = "Unexpected HTTP status code: ";

    public DaemonResponseException(final String s) {
        super(MSG + s);
    }

}
