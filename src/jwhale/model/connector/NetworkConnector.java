package jwhale.model.connector;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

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
     * HTTP status code for successful request.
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
                .GET()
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
    public final void sendRequest(final Call req) {
        System.out.println("TEST");

    }
    @Override
    public final boolean isConnected() {
        return this.connected;
    }
    /**
     * Private method, used in request creation process for URL format.
     * @return
     */
    private String urlBuilder() {
        return this.url + ":" + this.port;
    }

    @Override
    public void getResponse() {
        // TODO Auto-generated method stub

    }

}
