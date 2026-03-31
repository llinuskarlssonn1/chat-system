package main.server;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;


public class ClientHandler extends ChatServer implements Runnable {
    
    Thread thread;
    private Socket socket;
    public ClientHandler (Socket socket) {
        this.socket = socket;
    }

    public void sendMsg(String msg) {
        try {
            PrintWriter pWriter = new PrintWriter(socket.getOutputStream(), true);
            pWriter.println(msg);
        } catch (Exception e) {
            System.out.println("PrintWriter failed to start");
        }
    }

    public void run() {
        try (BufferedReader bReader = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            System.out.println("BufferedReader created");

            while (true) {
                String msgFromClient = bReader.readLine();
                System.out.println("From client: '" + msgFromClient + "'");

                if (msgFromClient.equals("BYE")) {
                    sendMsg("Connections closed");
                    socket.close();
                    break;
                }
                // sendMsg("Server echo: '" + msgFromClient + "'");
                broadcast("Server echo: '" + msgFromClient + "'");

                // pWriter.println("Server echo: '" + msgFromClient + "'");

            }
        } catch (Exception e) {
            System.out.println("Couldn't start BufferedReader or PrintWriter");
            e.printStackTrace();
        }
    }

}
