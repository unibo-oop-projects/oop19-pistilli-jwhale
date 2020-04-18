package jwhale.model;

import java.net.http.HttpResponse;

public class ResponseValidator {
    private static final int DEF_OK = 200;
    private int okStatusCode = DEF_OK;

    public final void setStatusCode(final int okStatusCode) {
        this.okStatusCode = okStatusCode;
    }

    public final boolean validate(final HttpResponse<String> response) {
        return !(response.statusCode() != okStatusCode);
    }

}
