Program 8: Develop a program on a datagram socket for client/server to display the messages on client side, typed at the server side.

DatagramServer:
import java.net.*;
import java.util.Scanner;

public class DatagramServer {
    public static void main(String[] args) {
        try {
            DatagramSocket serverSocket = new DatagramSocket(9876); // Server socket bound to port 9876
            Scanner scanner = new Scanner(System.in);

            System.out.println("Server is running...");

            while (true) {
                System.out.print("Enter a message to send to the client: ");
                String message = scanner.nextLine();
                byte[] sendData = message.getBytes();

                // Sending the message to a specific client
                InetAddress clientAddress = InetAddress.getByName("localhost"); // Assuming client is on the same machine
                int clientPort = 9877; // Client's port
                DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, clientAddress, clientPort);

                serverSocket.send(sendPacket);
                System.out.println("Message sent to client.");

                if (message.equalsIgnoreCase("exit")) {
                    System.out.println("Server is shutting down...");
                    break;
                }
            }
            serverSocket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

DatagramClient:
import java.net.*;

public class DatagramClient {
    public static void main(String[] args) {
        try {
            DatagramSocket clientSocket = new DatagramSocket(9877); // Client socket bound to port 9877
            byte[] receiveData = new byte[1024];

            System.out.println("Client is running and waiting for messages...");

            while (true) {
                // Receiving message from the server
                DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
                clientSocket.receive(receivePacket);

                String message = new String(receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println("Message from server: " + message);

                if (message.equalsIgnoreCase("exit")) {
                    System.out.println("Client is shutting down...");
                    break;
                }
            }
            clientSocket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

Output: 
       

