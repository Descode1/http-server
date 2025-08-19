import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;


public class Main {
    public static void main(String[] args) throws Exception {
        try (ServerSocket server = new ServerSocket(6969)) {

            System.out.println("listening for connection on port 6969");
            while (true) {
                try (Socket client = server.accept()) {

                    BufferedReader reader = new BufferedReader(new InputStreamReader(client.getInputStream()));
                    String requestLine = reader.readLine();
                    if (requestLine == null || requestLine.isEmpty()) continue;
                    System.out.println(requestLine);
                    String[] parts = requestLine.split(" ");
                    String path = parts.length > 1 ? parts[1] : "/";

                    String body;
                    if ("/".equals(path)) {
                        Path filePath = Path.of("index.html");
                        body = Files.readString(filePath, StandardCharsets.UTF_8);
                    } else if ("/hello".equals(path)) {
                        body = "<html><body><h1>Hello from /hello path!</h1></body></html>";
                    } else {
                        body = "<html><body><h1>404 Not Found</h1></body></html>";
                    }


                    String httpResponse = "HTTP/1.1 200 OK\r\n" +
                            "Content-Type: text/html; charset=UTF-8\r\n" +
                            "Content-Length: " + body.getBytes(StandardCharsets.UTF_8).length + "\r\n" +
                            "\r\n" +
                            body;

                    client.getOutputStream()
                            .write(httpResponse.getBytes(StandardCharsets.UTF_8));
                }
            }
        }
    }
}