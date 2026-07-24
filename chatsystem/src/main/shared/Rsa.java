package main.shared;

import java.security.KeyPair;
import java.security.KeyPairGenerator;

public class Rsa {
    
    public static KeyPair rsa_key_generator() throws Exception {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(2048);
        return keyPairGenerator.generateKeyPair();
    }

}
