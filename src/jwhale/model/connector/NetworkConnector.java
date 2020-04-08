package jwhale.model.connector;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.StringJoiner;

import jwhale.model.engine.Call;
/**
 * Connector for Docker daemons listening on TCP socket.
 *
 */
public class NetworkConnector implements Connector {
    /**
     * URL of Docker daemon TCP socket.
     */
    private final String url;
    /**
     * Port of Docker daemon TCP socket.
     */
    private final String port;
    /**
     * HTTP Client.
     */
    private final HttpClient httpClient;
    /**
     * Connection status.
     */
    private boolean connected;
    /**
     * HTTP status code for successful connection.
     */
    private static final int OK_STATUS = 200;
    /**
     * Timeout duration for HTTP client.
     */
    private static final long TIME = 5;
    /**
     * NetworkConnector constructor.
     * 
     * @param url - daemon TCP socket address
     * @param port - daemon TCP socket port
     */
    public NetworkConnector(final String url, final String port) {
        this.url = url;
        this.port = port;
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(TIME))
                .build();
        this.connected = false;
    }

    @Override
    public final void connect() throws ConnectionException, DaemonResponseException {
        final HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlBuilder() + "/version"))
                .setHeader("User-Agent", "JWhale")
                .build();
        HttpResponse<String> response;
        try {
            response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            connected = (response.statusCode() == OK_STATUS) ? true : false;
            if (!connected) {
                throw new DaemonResponseException(String.valueOf(response.statusCode()));
            }
        } catch (IOException | InterruptedException e) {
            throw new ConnectionException();
        }
    }
    @Override
    public final void sendRequest(final Call req) throws ConnectionException {
        final HttpRequest request = HttpRequest.newBuilder()
                .method(req.getMethod().name(), 
                        HttpRequest.BodyPublishers.ofString(this.getBody(req)))
                .uri(URI.create(getURI(req)))
                .setHeader("User-Agent", "JWhale")
                .build();
        HttpResponse<String> response;
        try {
            response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println(response.body());
            System.out.println(getURI(req));
        } catch (IOException | InterruptedException e) {
            throw new ConnectionException();
        }
    }
    @Override
    public void getResponse() {
        // TODO Auto-generated method stub

    }
    @Override
    public final boolean isConnected() {
        return this.connected;
    }
    /*
     * Used in request creation process for URL format.
     */
    private String urlBuilder() {
        return this.url + ":" + this.port;
    }
    /*
     * Used in request creation process for body format
     */
    private String getBody(final Call req) {
        if (req.getRequestBody().isEmpty()) {
            return "";
        } else {
            return req.getRequestBody().get();
        }
    }
    private String getURI(final Call req) {
        StringJoiner joiner = new StringJoiner("&");
        final String tmp = urlBuilder() + req.getEndPoint().getURI() + "?";
        if (req.getQueryParams().isPresent()) {
            req.getQueryParams().get().entrySet().stream().forEach(e -> {
                joiner.add(e.getKey() + "=" + e.getValue());
            });
        }
        return tmp + joiner.toString();
    }
}
