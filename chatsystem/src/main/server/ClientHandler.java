package main.server;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;


public class ClientHandler implements Runnable {
    
    private Socket socket;
    public ClientHandler (Socket socket) {
        this.socket = socket;
    }

        public void run() {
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
            } catch (Exception e) {
                System.out.println("Couldn't start BufferedReader or PrintWriter");
            }
        }

}
