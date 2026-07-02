package main.client;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;

public class Reciver implements Runnable {
    private Socket socket;

    public Reciver (Socket socket) {
        this.socket = socket;
    }
    
    public void run() {
        try(BufferedReader bReader = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            while (true) { //An infinite loop where we are waiting for a message from the server, then printing it
                String msg = bReader.readLine();
                System.out.println(msg);
            }
        } catch (Exception e) {
            System.out.println("Couln't open BufferedReader");
        }

    }
}
