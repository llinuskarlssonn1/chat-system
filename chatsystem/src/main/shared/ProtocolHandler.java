package main.shared;

import java.io.IOException;

import main.shared.Message.MessageType;

public class ProtocolHandler {

     public static void main(String[] args) throws IOException {
        String msg = ProtocolHandler.encode(new Message(MessageType.CONNECT, "Linus", "Detta är mitt meddelande"));
        System.out.println(msg);
     }

    public static String encode(Message msg) { //Flattens the message into a String before sent over the network
        return msg.getMsgType() + "|" + msg.getSender() + "|" + msg.getMsg();
    }

    public static Message decode(String msg) { //Makes the string a Message again after it has been recived
        String[] parts = msg.split("\\|");
        Message.MessageType type = Message.MessageType.valueOf(parts[0]);
        return new Message(type, parts[1], parts[2]);
    }
    
}
