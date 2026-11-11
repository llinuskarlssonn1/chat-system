package main.server;

import main.shared.Shared;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.List;

public class ChatServer {

    static List<ClientHandler> clientList = new CopyOnWriteArrayList<ClientHandler>(); //Create a list for every active client
    public static void main(String[] args) throws IOException {

        ChatServer chatServer = new ChatServer();
        chatServer.startServer();

    }

    public void startServer() {
        try (ServerSocket serverSocket = new ServerSocket(Shared.PORT)) { //Creates a server socket and listens in on a shared port
            System.out.println("The server has started on port: " + Shared.PORT);

            while (true) {
                try {
                    Socket socket = serverSocket.accept(); //Waits for a client to connect to the server 
                    System.out.println("A client has connected");

                    ClientHandler clientHandler = new ClientHandler(socket, this); //Creates a ClientHandler that will communicate with the client                    
                    clientList.add(clientHandler); //Adds the newly created clientHandler to the client-list
                    System.out.println("Number of connected clients: " + clientList.size());

                    Thread thread = new Thread(clientHandler); 
                    thread.start(); //Starts a thread for the newly connected client
                } catch(Exception e) {
                    System.out.println("The client couldn't connect");
                } 
            }
            

        } catch (IOException ie) {
            System.out.println("The server couldn't start");
        }
    }


    public void broadcast(String msg, String name) { //Goes through the entire clientlist and send a specific message to each client using sendMsg (ClientHandler)
        for (int i = 0; i < clientList.size(); i++) {
            if(clientList.get(i).getUsername().equals("noName")) {
            }
            else if(!clientList.get(i).getUsername().equals(name)) {
                clientList.get(i).sendMsg(msg);
            }
        }
    }
    
}
