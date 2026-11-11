package main.shared;
import java.nio.charset.StandardCharsets;
import java.nio.file.StandardWatchEventKinds;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import main.client.ChatClient;

public class Aes {

    private static KeyGenerator keyGenerator;
    
    public static SecretKey aes_key_generator() throws Exception { //Generate an AES-key
        keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(128); //Keysize
        return keyGenerator.generateKey();

    }

    public static String encrypt(String msg) throws Exception { //Encrypts a message using the AES-key
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, ChatClient.currentAesKey);

        byte[] encryptedBytes = cipher.doFinal(msg.getBytes(StandardCharsets.UTF_8));
        
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }

    public static String decrypt(String msg) throws Exception { //Decrypts a message using the AES-key
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.DECRYPT_MODE, ChatClient.currentAesKey);
        
        byte[] encryptedBytes = Base64.getDecoder().decode(msg);
        byte[] decryptedBytes = cipher.doFinal(encryptedBytes);
        
        return new String(decryptedBytes, StandardCharsets.UTF_8);
    }

}
