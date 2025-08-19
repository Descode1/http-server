import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {
    public static void main(String[] args) throws Exception{
        final ServerSocket server = new ServerSocket(6969);
        System.out.println("listening for connection on port 6969");
        while (true){
            final Socket client = server.accept();
            InputStreamReader inputStreamReader = new InputStreamReader(client.getInputStream());
            BufferedReader reader = new BufferedReader(inputStreamReader);
            String line = reader.readLine();
            while (!line.isEmpty()){
                System.out.println(line);
                line = reader.readLine();
            }

        }
    }
}