import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

class MD5HASH {

    private static final int SHIFT = 3;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a word: ");
        String input = scanner.nextLine();

        String md5Hash = generateMD5(input);
        String encryptedWord = encrypt(input, SHIFT);
        String decryptedWord = decrypt(encryptedWord, SHIFT);

        System.out.println("MD5 Hash: " + md5Hash);
        System.out.println("Encrypted Word: " + encryptedWord);
        System.out.println("Decrypted Word: " + decryptedWord);

        scanner.close();
    }

    // MD5 hash generation method
    private static String generateMD5(String text) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] hashBytes = messageDigest.digest(text.getBytes(StandardCharsets.UTF_8));

            StringBuilder hashBuilder = new StringBuilder();
            for (byte b : hashBytes) {
                hashBuilder.append(String.format("%02x", b));
            }

            return hashBuilder.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("MD5 algorithm is not available.", e);
        }
    }

    // Encryption method using Caesar cipher
    private static String encrypt(String text, int shift) {
        StringBuilder encrypted = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                encrypted.append((char) ('a' + (c - 'a' + shift) % 26));
            } else if (c >= 'A' && c <= 'Z') {
                encrypted.append((char) ('A' + (c - 'A' + shift) % 26));
            } else {
                encrypted.append(c);
            }
        }

        return encrypted.toString();
    }

    // Decryption method using Caesar cipher
    private static String decrypt(String text, int shift) {
        return encrypt(text, 26 - (shift % 26));
    }
}