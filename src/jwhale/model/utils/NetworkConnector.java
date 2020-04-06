package jwhale.model.utils;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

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
     * NetworkConnector constructor.
     * 
     * @param url - daemon TCP socket address
     * @param port - daemon TCP socket port
     */
    public NetworkConnector(final String url, final String port) {
        this.url = url;
        this.port = port;
        this.httpClient = HttpClient.newBuilder().build();
    }
    /**
     * This method tries to connect to the Docker daemon.
     */
    @Override
    public void connect() {
        final HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(urlBuilder() + "/version"))
                .setHeader("User-Agent", "JWhale")
                .build();
        try {
            HttpResponse<String> response;
            response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            connected = (response.statusCode() == OK_STATUS) ? true : false;
        } catch (IOException | InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }
    @Override
    public void sendRequest(final Call req) {
        // TODO Auto-generated method stub

    }
    /**
     * Get connection status.
     */
    @Override
    public boolean isConnected() {
        return this.connected;
    }
    private String urlBuilder() {
        return this.url + ":" + this.port;
    }

}
