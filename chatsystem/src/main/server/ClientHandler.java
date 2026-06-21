package main.server;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.channels.Pipe.SourceChannel;


public class ClientHandler implements Runnable {
    
    private Socket socket;
    private ChatServer server;
    private PrintWriter pWriter;

    public ClientHandler (Socket socket, ChatServer server) {
        this.socket = socket;
        this.server = server;

        try {this.pWriter = new PrintWriter(socket.getOutputStream(), true);} 
        catch (Exception e) {System.out.println("PrintWriter failed to start");}
    }


        public void sendMsg(String msg) {
            if (pWriter != null) {
                pWriter.println(msg);
            }
        }

        public void run() {
            try (BufferedReader bReader = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
                System.out.println("BufferedReader created");

                while (true) {
                    String msgFromClient = bReader.readLine();

                    if (msgFromClient == null) {
                        System.out.println("Client disconnected abruptly");
                        break;
                    }

                    System.out.println("From client: '" + msgFromClient + "'");

                    if (msgFromClient.equals("BYE")) {
                        sendMsg("Connections closed");
                        socket.close();
                        break;
                    }

                    server.broadcast("Server echo: '" + msgFromClient + "'");
                }
            } catch (Exception e) {
                System.out.println("Couldn't start BufferedReader or PrintWriter");
                e.printStackTrace();
            }
        } 
    }