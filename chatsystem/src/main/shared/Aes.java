package main.shared;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.ExemptionMechanismSpi;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

public class Aes {

    private static KeyGenerator keyGenerator;
    
    public static SecretKey aes_key_generator() throws Exception { //Generate a aes-key
        keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(128); //Keysize
        return keyGenerator.generateKey();

    }

    public static String encrypt(String msg) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, Shared.SECRET_KEY);

        byte[] encryptedBytes = cipher.doFinal(msg.getBytes());
        
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }

    public static String decrypt(String msg) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.DECRYPT_MODE, Shared.SECRET_KEY);
        
        byte[] encryptedBytes = Base64.getDecoder().decode(msg);
        byte[] decryptedBytes = cipher.doFinal(encryptedBytes);
        
        return new String(decryptedBytes);
    }

}
