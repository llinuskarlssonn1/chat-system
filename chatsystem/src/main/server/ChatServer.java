package main.server;

import main.shared.Shared;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class ChatServer {

    static ArrayList<ClientHandler> clientList = new ArrayList<ClientHandler>();
    public static void main(String[] args) throws IOException {

        ChatServer server = new ChatServer();
        server.startServer();

    }

    public void startServer() {
        try (ServerSocket serverSocket = new ServerSocket(Shared.PORT)) { //Creates a server socket and listens in on a certain port
            System.out.println("The server has started on port: " + Shared.PORT);


            while (true) {
                try {
                    Socket socket = serverSocket.accept();
                    System.out.println("A client has connected");
                    ClientHandler client = new ClientHandler(socket, this);
                    clientList.add(client);

                    System.out.println("Number of connected clients: " + clientList.size());

                    Thread thread = new Thread(client);
                    thread.start();
                } catch(Exception e) {
                    System.out.println("The client couldn't connect");
                } 
            }
            

        } catch (IOException ie) {
            System.out.println("The server couldn't start");
        }
    }


    public void broadcast(String msg) {
        for (int i = 0; i < clientList.size(); i++) {
            clientList.get(i).sendMsg(msg);
        }
    }
    
}
