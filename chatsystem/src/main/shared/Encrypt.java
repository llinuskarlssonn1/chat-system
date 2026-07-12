package main.shared;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.ExemptionMechanismSpi;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

public class Encrypt {
    
    public static String encrypt(String msg) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, Shared.SECRET_KEY);
        byte[] encryptedBytes = cipher.doFinal(msg.getBytes());
        String encryptedText = Base64.getEncoder().encodeToString(encryptedBytes);
        return encryptedText;
    }

    public static String decrypt(String msg) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.DECRYPT_MODE, Shared.SECRET_KEY);
        byte[] decryptedBytes = cipher.doFinal(msg.getBytes());
        String decryptedText = Base64.getEncoder().encodeToString(decryptedBytes);
        return decryptedText;
    }

}
