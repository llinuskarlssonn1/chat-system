package main.shared;

public class Message {
    
    public enum MessageType {
        CONNECT,
        CHAT,
        DISCONNECT
    }

    private MessageType type;
    private Sender sender;
    private String msg;

    public Message(MessageType type ,Sender sender, String msg) {
        this.type = type;
        this.sender = sender;
        this.msg = msg;
    }

    public MessageType getMsgType() { return this.type; }
    public Sender getSender() { return this.sender; }
    public String getMsg() { return this.msg; }


}
