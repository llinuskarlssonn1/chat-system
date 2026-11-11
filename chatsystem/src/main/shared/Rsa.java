package main.shared;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Base64;

import javax.crypto.Cipher;

public class Rsa {
    
    public static KeyPair rsa_key_generator() throws Exception { //Creates a public key and a private key
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(2048);
        return keyPairGenerator.generateKeyPair();
    }

    public static String encryptAESKey(byte[] aesKeyBytes, PublicKey publicKey) throws Exception { //Encrypts the AES-key using the receiver's public key
    Cipher cipher = Cipher.getInstance("RSA");
    cipher.init(Cipher.ENCRYPT_MODE, publicKey);
    byte[] encryptedBytes = cipher.doFinal(aesKeyBytes);
    
    // Convert to Base64 string for safe network transmission
    return Base64.getEncoder().encodeToString(encryptedBytes);
    }

    public static byte[] decryptAESKey(String encryptedBase64, PrivateKey privateKey) throws Exception { //Decrypts the AES-key using your own private key
    Cipher cipher = Cipher.getInstance("RSA");
    cipher.init(Cipher.DECRYPT_MODE, privateKey);
    
    byte[] encryptedBytes = Base64.getDecoder().decode(encryptedBase64);
    return cipher.doFinal(encryptedBytes);
    }

}
