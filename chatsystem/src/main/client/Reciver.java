package main.client;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;

import main.shared.Aes;
import main.shared.Message;
import main.shared.ProtocolHandler;

public class Reciver implements Runnable {
    private Socket socket;
    private String decryptedMsg;

    public Reciver (Socket socket) {
        this.socket = socket;
    }
    
    public void run() {
        try(BufferedReader bReader = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            while (true) { //An infinite loop where we are waiting for a message from the server, then printing it
                String msgFromServer = bReader.readLine();
                Message msg = ProtocolHandler.decode(msgFromServer);
                if (msg.getMsgType().equals(Message.MessageType.CHAT)) {
                    decryptedMsg = Aes.decrypt(msg.getMsg());
                } else {
                    decryptedMsg = msg.getMsg();
                }

                System.out.println(msg.getMsgType() + "." + msg.getSender().getName() + ": " + decryptedMsg); //Visual on the server-side
            }
        } catch (Exception e) {
            System.out.println("Couln't open BufferedReader");
        }

    }
}
