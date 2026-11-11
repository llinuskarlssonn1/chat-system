package main.client;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

import javax.crypto.spec.SecretKeySpec;

import main.shared.Aes;
import main.shared.Message;
import main.shared.ProtocolHandler;
import main.shared.Rsa;
import main.shared.Sender;

public class Reciver implements Runnable {
    private Socket socket;
    private String decryptedMsg;
    private PrintWriter pWriter;
    private Sender sender;

    public Reciver (Socket socket, PrintWriter pWriter, Sender sender) {
        this.socket = socket;
        this.pWriter = pWriter;
        this.sender = sender;
    }
    
    public void run() {
        try(BufferedReader bReader = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            while (true) { //An infinite loop where we are waiting for a message from the server, then printing it
                String msgFromServer = bReader.readLine();
                Message msg = ProtocolHandler.decode(msgFromServer);

                if (msg.getMsgType().equals(Message.MessageType.CONNECT)) { //If Message.Type is CONNECT we will encrypt our AES-key and send it
                    String encryptedAesKey = Rsa.encryptAESKey(ChatClient.currentAesKey.getEncoded(), msg.getSender().getPublicKey()); 
                    Message keyShareMsg = new Message(Message.MessageType.KEY, sender, encryptedAesKey);
                    pWriter.println(ProtocolHandler.encode(keyShareMsg));
                    System.out.println("CONNECT." + msg.getSender().getName() + ": " + msg.getSender().getName() + " joined the chat!");
                } else if (msg.getMsgType().equals(Message.MessageType.KEY)) { // If Message.Type is KEY we will update our own AES-key
                    try {
                        byte[] decryptedBytes = main.shared.Rsa.decryptAESKey(msg.getMsg(), sender.getPrivateKey());
                        ChatClient.currentAesKey = new SecretKeySpec(decryptedBytes, "AES");
                    } catch (Exception e) {}
                    

                } else if (msg.getMsgType().equals(Message.MessageType.CHAT)) { // If Message.Type is CHAT we will print it
                    decryptedMsg = Aes.decrypt(msg.getMsg());
                    System.out.println(msg.getMsgType() + "." + msg.getSender().getName() + ": " + decryptedMsg); //Visual on the client-side
                } else {
                    decryptedMsg = msg.getMsg();
                    System.out.println(msg.getMsgType() + "." + msg.getSender().getName() + ": " + decryptedMsg); //Visual on the client-side
                }

            }
        } catch (Exception e) {
            System.out.println("Couln't open BufferedReader");
        }

    }
}
