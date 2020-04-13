package jwhale.model.engine;
/**
 * Checked exception, this is thrown when configurator has not been set up. 
 * It wraps NullPointerException.
 */
public class ConverterException extends Exception {
    /**
     * Generated serial version.
     */
    private static final long serialVersionUID = -2929988552942270635L;
    /**
     * Error message.
     */
    private static final String MSG = "Configurator has not been set up.";

    public ConverterException() {
        super(MSG);
    }
}
