package main.client;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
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

            try (PrintWriter pWriter = new PrintWriter(socket.getOutputStream(), true);
                 BufferedReader bReader = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
                System.out.println("Succesfully created pWriter and bReader on client-side");
                Scanner scanner = new Scanner(System.in);
                Thread thread = new Thread(new Reciver(socket));
                thread.start();

                while (true) {
                    String msgToSend = scanner.nextLine();
                    pWriter.println(msgToSend);
                }
            }  catch (Exception e) {
                System.out.println("Something went wrong with pWriter and bReader.");
            }

            
        } catch (Exception e) {
            System.out.println("Exeption when initializing client socket");
        }

    }
    
}
