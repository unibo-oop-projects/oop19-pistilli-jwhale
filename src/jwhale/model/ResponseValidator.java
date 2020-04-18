package jwhale.model;

import java.net.http.HttpResponse;
import jwhale.model.connector.DaemonResponseException;

public class ResponseValidator {
    private static final int DEF_OK = 200;
    private int okStatusCode = DEF_OK;

    public final void setStatusCode(final int okStatusCode) {
        this.okStatusCode = okStatusCode;
    }

    public final void validate(final HttpResponse<String> response) throws DaemonResponseException {
        if (response.statusCode() != okStatusCode) {
                throw new DaemonResponseException(String.valueOf(response.statusCode()));
        }
    }

}
