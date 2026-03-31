package main.server;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;


public class ClientHandler implements Runnable {
    
    private Socket socket;
    private ChatServer server;

    public ClientHandler (Socket socket, ChatServer server) {
        this.socket = socket;
        this.server = server;
    }


    try(PrintWriter pWriter = new PrintWriter(socket.getOutputStream())) {
        public void sendMsg(String msg) {
            try {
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

                    server.broadcast("Server echo: '" + msgFromClient + "'");
                }
            } catch (Exception e) {
                System.out.println("Couldn't start BufferedReader or PrintWriter");
                e.printStackTrace();
            }
        } catch (Exception e) {
            System.out.println("Oops");
        }
    }

}
