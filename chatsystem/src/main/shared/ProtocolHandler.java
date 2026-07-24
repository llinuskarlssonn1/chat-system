package main.shared;

import java.io.IOException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

import main.shared.Message.MessageType;

public class ProtocolHandler {

     public static void main(String[] args) throws IOException {
        // String msg = ProtocolHandler.encode(new Message(MessageType.CONNECT, "Linus", "Detta är mitt meddelande"));
        // System.out.println(msg);
     }

    public static String encode(Message msg) { //Flattens the message into a String before sent over the network
        String name = msg.getSender().getName();
        PublicKey publicKey = msg.getSender().getPublicKey();

        String pubKeyStr = Base64.getEncoder().encodeToString(publicKey.getEncoded());

        return msg.getMsgType() + "|" + name + "|" + pubKeyStr + "|" + msg.getMsg();
    }

    public static Message decode(String msg) throws Exception { //Makes the string a Message again after it has been recived
        String[] parts = msg.split("\\|", 4);
        
        Message.MessageType type = Message.MessageType.valueOf(parts[0]);
        String senderName = parts[1];
        String pubKeyStr = parts[2];
        String message = parts[3];

        PublicKey publicKey = null;
        byte[] publicBytes = Base64.getDecoder().decode(pubKeyStr);
        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(publicBytes);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        publicKey = keyFactory.generatePublic(keySpec);

        Sender reconstructedSender = new Sender(senderName, publicKey, null);

        return new Message(type, reconstructedSender, message);
    }
    
}
