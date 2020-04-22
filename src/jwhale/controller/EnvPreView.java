package jwhale.controller;

public class EnvPreView {

    private final String url;
    private final String port;
    private final String name;

    public EnvPreView(final String url, final String port, final String name) {
        this.url = url;
        this.port = port;
        this.name = name;
    }

    public final String getUrl() {
        return url;
    }

    public final String getPort() {
        return port;
    }

    public final String getName() {
        return name; 
    }

}
