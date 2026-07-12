package main.shared;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

public class Shared {
    public static final int PORT = 1234;
    public static final SecretKey SECRET_KEY = new SecretKeySpec("VerySecretKey111".getBytes(), "AES");
}
