package main.shared;

public class Message {
    
    public enum MessageType {
        CONNECT,
        CHAT,
        DISCONNECT
    }

    private MessageType type;
    private String sender;
    private String msg;

    public Message(MessageType type ,String sender, String msg) {
        this.type = type;
        this.sender = sender;
        this.msg = msg;
    }

    public MessageType getMsgType() { return this.type; }
    public String getSender() { return this.sender; }
    public String getMsg() { return this.msg; }


}
