package main.client;

import java.net.Socket;
import java.net.SocketException;

import main.shared.Shared;

public class ChatClient {

    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", Shared.PORT)) {
            System.out.println("Sucessfully created a socket on client-side");

            
        } catch (Exception e) {
            System.out.println("Exeption when initializing client socket");
        }

    }
    
}
