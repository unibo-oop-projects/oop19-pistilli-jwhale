package jwhale.model.engine;

import java.util.Map;
import java.util.Optional;

import jwhale.model.engine.container.Command;
//Invoker
/**
 * Class for converter object, from configured operation create immutable Call
 * suitable for Connector.
 */
public class Converter {
    private Command configurator;
    /**
     * Set configured operation to convert.
     * @param command
     */
    public final void setConfigurator(final Command command) {
         configurator = command;
    }
    /**
     * Converts from logic operation object configurator to Call object, suitable for Connector.
     * @return Call object, ready to send to Docker daemon.
     * @throws ConverterException 
     */
    public final Call<Optional<String>, Optional<Map<String, String>>> convert() 
            throws ConverterException {
        if (configuratorCheck()) {
            return configurator.buildCall();
        } else {
            throw new ConverterException();
        }
    }

    private boolean configuratorCheck() {
        return configurator != null;
    }
}
