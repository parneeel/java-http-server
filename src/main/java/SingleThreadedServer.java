import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class SingleThreadedServer {
   public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(8080);
        Socket clientSocket = serverSocket.accept();
        BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

        String line;
        while ((line = in.readLine()) !=null){
            System.out.println(line);
            if(line.isEmpty()){
                break;
            }
        }
       PrintWriter out = new PrintWriter(clientSocket.getOutputStream());
       out.println("HTTP/1.1 200 OK");
       out.println("Content-Type: text/plain");
       out.println("");
       out.println("Hello from Java Server!");
       out.flush();
       clientSocket.close();
       serverSocket.close();
    }
}
