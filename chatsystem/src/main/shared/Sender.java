package main.shared;

import java.security.PrivateKey;
import java.security.PublicKey;

public class Sender { //A class representing a sender/user
    
    private String name;
    private PublicKey publicKey;
    private PrivateKey privateKey;

    public Sender(String name, PublicKey publicKey, PrivateKey privateKey) {
        this.name = name;
        this.publicKey = publicKey;
        this.privateKey = privateKey;
    }

    public String getName() {
        return this.name;
    }

    public PublicKey getPublicKey() {
        return this.publicKey;
    }

    public PrivateKey getPrivateKey() {
        return this.privateKey;
    }
}
