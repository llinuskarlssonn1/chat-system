package main.server;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

import main.shared.Aes;
import main.shared.Message;
import main.shared.ProtocolHandler;
import main.shared.Message.MessageType;

public class ClientHandler implements Runnable {
    
    private Socket      serverSocket;
    private ChatServer  server;
    private String      name;
    private PrintWriter pWriter;
    private String      username = "noName";
    private String      decryptedMsg;

    public ClientHandler (Socket serverSocket, ChatServer server) {
        this.serverSocket = serverSocket;
        this.server = server;

        try {this.pWriter = new PrintWriter(serverSocket.getOutputStream(), true);}
        catch (Exception e) {System.out.println("PrintWriter failed to start");}
    }

    public String getUsername() {
        return this.username;
    }

    public void sendMsg(String msg) { //Sends a certain message from the server to a client
        if (pWriter != null) {
            pWriter.println(msg);
        }
    }

    public void run() {
        try (BufferedReader bReader = new BufferedReader(new InputStreamReader(serverSocket.getInputStream()))) {
            System.out.println("BufferedReader created");

            while (true) {
                String msgFromClient = bReader.readLine(); //Waits for an incoming message from a client

                if (msgFromClient == null) { 
                    System.out.println("Client disconnected abruptly");
                    break;
                }

                Message msg = ProtocolHandler.decode(msgFromClient);
                // if (msg.getMsgType() == MessageType.CHAT) {
                //     decryptedMsg = Aes.decrypt(msg.getMsg());
                // } else {
                //     decryptedMsg = msg.getMsg();
                // }

                this.username = msg.getSender().getName();

                // System.out.println(msg.getMsgType() + "." + msg.getSender() + ": " + decryptedMsg); //Visual on the server-side

                System.out.println("Clients name: " + msg.getSender().getName());
                System.out.println("Clients msg: " + msgFromClient);

                if (msg.getMsgType().equals(Message.MessageType.DISCONNECT)) { //If client sends "BYE" then we will shut down the connection
                    sendMsg("Connections closed");
                    serverSocket.close();
                    break;
                } else {
                    server.broadcast(msgFromClient, msg.getSender().getName()); //Else we will echo the message to all connected clients (like a group-chat)
                }
            }
        } catch (Exception e) {
            System.out.println("Couldn't start BufferedReader or PrintWriter");
            e.printStackTrace();
        } 
    } 
}