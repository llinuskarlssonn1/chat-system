package main.server;

import main.shared.Shared;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ChatServer {
    public static void main(String[] args) throws IOException {

        try (ServerSocket serverSocket = new ServerSocket(Shared.PORT)) {
            System.out.println("Servern har startats på port: " + Shared.PORT);

            while (true) {
                
                try (Socket socket = serverSocket.accept()) {
                    System.out.println("En klient har anslutit sig");

                    socket.close();

                    System.out.println("Socket har stängt igen");

                } catch (IOException ie) {
                    System.out.println("Klienten lyckades inte ansluta sig");
                }

            }

        } catch (IOException ie) {
            System.out.println("Servern kunde inte startas");
        }













        
        
        // Socket socket = null;
        // ServerSocket server_socket = null;

        // server_socket = new ServerSocket(1234);

        // while (true) {
        //     try {
        //         socket = server_socket.accept();

        //         System.out.println("Connection made!");

        //         // socket.close();
        //     } catch (Exception e) {
        //         System.out.println("There was an exption");
        //         // socket.close();
        //     } finally {
        //         socket.close();
        //     }
        // }

    }
    
}
