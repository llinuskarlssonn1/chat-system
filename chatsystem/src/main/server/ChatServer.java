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
                    Thread thread = new Thread(new ClientHandler(socket));
                    thread.start();
                    
                } catch (IOException ie) {
                    System.out.println("The client couldn't connect");
                }
            }

        } catch (IOException ie) {
            System.out.println("The server couldn't start");
        }

    }
    
}
