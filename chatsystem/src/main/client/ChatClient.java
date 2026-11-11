package main.client;

import java.io.PrintWriter;
import java.net.Socket;
import java.security.KeyPair;
import java.security.PublicKey;
import java.security.PrivateKey;
import java.util.Scanner;

import javax.crypto.SecretKey;

import main.shared.Aes;
import main.shared.Message;
import main.shared.ProtocolHandler;
import main.shared.Rsa;
import main.shared.Sender;
import main.shared.Shared;
import main.shared.Message.MessageType;

public class ChatClient {

    ProtocolHandler protocolHandler = new ProtocolHandler();
    public static volatile SecretKey currentAesKey;

    public static void main(String[] args) {
        ChatClient chatClient = new ChatClient();
        chatClient.chatClient();

    }

    public void chatClient() {
        try (Socket socket = new Socket("localhost", Shared.PORT)) { // Connects to the server's socket
            System.out.println("Sucessfully created a socket on client-side");

            try (PrintWriter pWriter = new PrintWriter(socket.getOutputStream(), true)) {
                System.out.println("Succesfully created pWriter on client-side");
               
                Scanner scanner = new Scanner(System.in); //Starts a scanner to read messages that the client wants to send

                KeyPair keyPair = Rsa.rsa_key_generator(); //Generates a public an private key
                PublicKey publicKey = keyPair.getPublic();
                PrivateKey privateKey = keyPair.getPrivate();
                currentAesKey = Aes.aes_key_generator(); //Generates a AES-key 

                System.out.println("What is your username for this session? "); //Gets the each users' username
                String username = scanner.nextLine();
                Sender sender = new Sender(username, publicKey, privateKey); //Create a new sender for each user

                Thread thread = new Thread(new Reciver(socket, pWriter, sender));
                thread.start(); //Starts a thread for reciving messages

                Message connectMsg = new Message(MessageType.CONNECT, sender, sender.getName() + " joined the chat!"); //Creates a new message to explain the username
                String connectMsg2 = ProtocolHandler.encode(connectMsg); //Encodes that message
                pWriter.println(connectMsg2); //Sends that message
            

                while (true) { //An infinite loop where we wait for a message, then sends it to the server
                    String msgToSend = scanner.nextLine();
                    String encryptedMsg = Aes.encrypt(msgToSend);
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
