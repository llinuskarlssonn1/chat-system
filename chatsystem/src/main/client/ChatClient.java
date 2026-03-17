package main.client;

import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.SocketException;
import java.util.Scanner;

import main.shared.Shared;

public class ChatClient {

    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", Shared.PORT)) { // Connects to the server's socket
            System.out.println("Sucessfully created a socket on client-side");

            try (PrintWriter pWriter = new PrintWriter(socket.getOutputStream(), true)) {
                
                Scanner scanner = new Scanner(System.in);

                while (true) {
                    String msgToSend = scanner.nextLine();
                    pWriter.println(msgToSend);
                }
            }

            
        } catch (Exception e) {
            System.out.println("Exeption when initializing client socket");
        }

    }
    
}
