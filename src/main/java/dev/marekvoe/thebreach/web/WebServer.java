package dev.marekvoe.thebreach.web;

import com.sun.net.httpserver.HttpServer;
import dev.marekvoe.thebreach.TheBreachPlugin;
import dev.marekvoe.thebreach.web.handlers.WebServerHealthContextHandler;

import java.net.InetSocketAddress;

public class WebServer {

    private final TheBreachPlugin plugin;
    private HttpServer server;

    public WebServer(TheBreachPlugin plugin) {
        this.plugin = plugin;
        start();
    }

    private void start() {
        try {
            int port = plugin.getConfig().getInt("web.port", 8080);

            this.server = HttpServer.create(new InetSocketAddress(port), 0);
            this.server.createContext("/health", new WebServerHealthContextHandler());
            this.server.setExecutor(null);
            this.server.start();

            plugin.getLogger().info("Web server started on port " + port);
        } catch (Exception e) {
            plugin.getLogger().severe("Failed to start web server: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void stop() {
        if (this.server != null) {
            this.server.stop(0);
            this.server = null;
            plugin.getLogger().info("Web server stopped.");
        }
    }
}