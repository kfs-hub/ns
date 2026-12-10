
Program 7 : Using TCP/IP sockets, write a client – server program to make the client send the file name and to make the server send back the contents of the requested file if present.
TCP Server Code:
import java.io.*;
import java.net.*;

public class FileServer {
    public static void main(String[] args) {
        int port = 1234; // Server port number

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server is running and waiting for a connection...");

            while (true) {
                // Accept incoming client connection
                Socket socket = serverSocket.accept();
                System.out.println("Client connected!");

                // Setup input and output streams
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

                // Read the requested file name from the client
                String fileName = in.readLine();
                System.out.println("Client requested file: " + fileName);

                // Check if the file exists and send its contents
                File file = new File(fileName);
                if (file.exists() && !file.isDirectory()) {
                    BufferedReader fileReader = new BufferedReader(new FileReader(file));
                    String line;

                    // Send file content line by line
                    while ((line = fileReader.readLine()) != null) {
                        out.println(line);
                    }
                    fileReader.close();
                    System.out.println("File sent successfully.");
                } else {
                    // Notify client that the file does not exist
                    out.println("Error: File not found.");
                    System.out.println("File not found.");
                }

                // Close connection with the client
                socket.close();
                System.out.println("Connection with client closed.");
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }
}
TCP Client Code:
import java.io.*;
import java.net.*;

public class FileClient {
    public static void main(String[] args) {
        String serverAddress = "localhost"; // Server address
        int port = 1234; // Server port number

        try (Socket socket = new Socket(serverAddress, port)) {
            System.out.println("Connected to the server!");

            // Setup input and output streams
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            // Send file name to the server
            BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));
            System.out.print("Enter the file name to request: ");
            String fileName = userInput.readLine();
            out.println(fileName);

            // Read and display the server's response
            System.out.println("File contents:");
            String line;
            while ((line = in.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.err.println("Client error: " + e.getMessage());
        }
    }
}
Output:
 

 


