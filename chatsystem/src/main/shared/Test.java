package main.shared;

public class Test {

    private String test_msg = "Hejsan vad gör du?";

    public static void main(String[] args) throws Exception {
        Test test = new Test();
        test.test();
    }

    public void test() throws Exception {
        System.out.println(test_msg);

        String encrypted_msg = Aes.encrypt(test_msg);

        System.out.println(encrypted_msg);

        String decrypted_msg = Aes.decrypt(encrypted_msg);

        System.out.println(decrypted_msg);

    }
    
}
