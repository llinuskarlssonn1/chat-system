package main.client;

import java.io.PrintWriter;
import java.net.Socket;
import java.security.KeyPair;
import java.security.PublicKey;
import java.security.PrivateKey;
import java.util.Scanner;

import main.shared.Aes;
import main.shared.Message;
import main.shared.ProtocolHandler;
import main.shared.Rsa;
import main.shared.Sender;
import main.shared.Shared;
import main.shared.Message.MessageType;

public class ChatClient {

    ProtocolHandler protocolHandler = new ProtocolHandler();

    public static void main(String[] args) {
        ChatClient chatClient = new ChatClient();
        chatClient.chatClient();

    }

    public void chatClient() {
        try (Socket socket = new Socket("localhost", Shared.PORT)) { // Connects to the server's socket
            System.out.println("Sucessfully created a socket on client-side");

            try (PrintWriter pWriter = new PrintWriter(socket.getOutputStream(), true)) {
                System.out.println("Succesfully created pWriter and bReader on client-side");
               
                Scanner scanner = new Scanner(System.in); //Starts a scanner to read messages that the client wants to send

                Thread thread = new Thread(new Reciver(socket));
                thread.start(); //Starts a thread for reciving messages

                KeyPair keyPair = Rsa.rsa_key_generator();
                PublicKey publicKey = keyPair.getPublic();
                PrivateKey privateKey = keyPair.getPrivate();

                System.out.println("What is your username for this session? "); 
                String username = scanner.nextLine();
                Sender sender = new Sender(username, publicKey, privateKey);

                Message connectMsg = new Message(MessageType.CONNECT, sender, sender.getName() + " joined the chat!"); //Sends out a message to explain the username.
                String connectMsg2 = ProtocolHandler.encode(connectMsg);
                pWriter.println(connectMsg2);
            

                while (true) { //An infinite loop where we wait for a message, then sends it to the server
                    String msgToSend = scanner.nextLine();
                    String encryptedMsg = Aes.encrypt(msgToSend);
                    // System.out.println("This is the encrypted message: " + encryptedMsg);
                    Message msg = new Message(MessageType.CHAT, sender, encryptedMsg);

                    String newMsg = ProtocolHandler.encode(msg);

                    pWriter.println(newMsg);
                }
            }  catch (Exception e) {
                System.out.println("Something went wrong with pWriter and bReader.");
            } 

            
        } catch (Exception e) {
            System.out.println("Exeption when initializing client socket");
        }
    }
    
}
