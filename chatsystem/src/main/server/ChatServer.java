package main.server;

import main.shared.Shared;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class ChatServer {
    public static void main(String[] args) throws IOException {

        try (ServerSocket serverSocket = new ServerSocket(Shared.PORT)) { //Creates a server socket and listens in on a certain port
            System.out.println("The server has started on port: " + Shared.PORT);

            while (true) {
                
                try (Socket socket = serverSocket.accept()) { //Listens for a connection and creates a socket on the server-side
                    System.out.println("A client has connected");
                    
                    try (BufferedReader bReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                         PrintWriter pWriter = new PrintWriter(socket.getOutputStream(), true)) {
                        System.out.println("BufferedReader and PrintWriter created");

                        while (true) {
                            String msgFromClient = bReader.readLine();
                            System.out.println("From client: '" + msgFromClient + "'");

                            if (msgFromClient.equals("BYE")) {
                                pWriter.println("Connection closed");
                                socket.close();
                                break;
                            }
                            pWriter.println("Server echo: '" + msgFromClient + "'");

                        }
                    }

                } catch (IOException ie) {
                    System.out.println("The client couldn't connect");
                }

                System.out.println("Client left");

            }

        } catch (IOException ie) {
            System.out.println("The server couldn't start");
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
