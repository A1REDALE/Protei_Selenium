package app;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.server.handler.ResourceHandler;

public class App {
    public static void main(String[] args) throws Exception {
        Server server = new Server(8080);
        ResourceHandler handler = new ResourceHandler();
        handler.setResourceBase("src/main/webapp");
        handler.setWelcomeFiles(new String[]{"qa-test.html"});
        server.setHandler(handler);
        server.start();
        System.out.println("Server: http://localhost:8080/qa-test.html");
        server.join();
    }
}
