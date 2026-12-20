package iscteiul.ista;

import com.sun.net.httpserver.HttpServer;
import iscteiul.ista.battleship.Tasks;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

/**
 * @author britoeabreu
 * @author adrianolopes
 * @author miguelgoulao
 */
public class App {

    public static void main(String[] args) throws IOException {
        String portEnv = System.getenv("PORT");

        // Modo web (para SnapDeploy / nuvem)
        if (portEnv != null) {
            int port = Integer.parseInt(portEnv);
            HttpServer server = HttpServer.create(new InetSocketAddress("0.0.0.0", port), 0);
            server.createContext("/", exchange -> {
                String html = "<!DOCTYPE html><html><head><meta charset='UTF-8'>"
                        + "<title>Discoveries Battleship Game</title></head>"
                        + "<body style='font-family:sans-serif;background:#061826;color:#e6f1ff;text-align:center;padding:3rem;'>"
                        + "<h1>🚢 Discoveries Battleship Game</h1>"
                        + "<p>Aplicação online em execução (Docker + SnapDeploy).</p>"
                        + "<p>O jogo original corre em modo interativo (CLI).</p>"
                        + "</body></html>";
                byte[] response = html.getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().add("Content-Type", "text/html; charset=UTF-8");
                exchange.sendResponseHeaders(200, response.length);
                exchange.getResponseBody().write(response);
                exchange.close();
            });
            server.start();
            System.out.println("Web server started on port " + port);
            return;
        }

        // Modo normal (terminal / Docker local)
        System.out.printf("\n***  Battleship Game ***\n");
        Tasks.taskB();
    }
}