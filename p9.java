Program 9: Develop a program for a simple RSA algorithm to encrypt and decrypt the data.
import java.math.BigInteger;
import java.util.Random;
import java.util.Scanner;

public class SimpleRSA {
    private BigInteger n, d, e;
    public SimpleRSA() {
        // Generate two random prime numbers
        BigInteger p = BigInteger.probablePrime(16, new Random());
        BigInteger q = BigInteger.probablePrime(16, new Random());
        // Calculate n = p * q
        n = p.multiply(q);
        // Calculate phi = (p - 1) * (q - 1)
        BigInteger phi = (p.subtract(BigInteger.ONE)).multiply(q.subtract(BigInteger.ONE));
        // Choose a public key e (commonly 65537, but let's choose a random prime here)
        e = BigInteger.probablePrime(8, new Random());
        // Calculate the private key d (modular inverse of e mod phi)
        d = e.modInverse(phi);
    }

    public BigInteger encrypt(BigInteger message) {
        return message.modPow(e, n); // Encrypt: message^e mod n
    }

    public BigInteger decrypt(BigInteger ciphertext) {
        return ciphertext.modPow(d, n); // Decrypt: ciphertext^d mod n
    }

    public static void main(String[] args) {
        SimpleRSA rsa = new SimpleRSA();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Public Key: (e = " + rsa.e + ", n = " + rsa.n + ")");
        System.out.println("Private Key: (d = " + rsa.d + ", n = " + rsa.n + ")");

        System.out.print("Enter a small number to encrypt (e.g., 42): ");
        BigInteger message = scanner.nextBigInteger();

        // Encrypt the message
        BigInteger encryptedMessage = rsa.encrypt(message);
        System.out.println("Encrypted Message: " + encryptedMessage);

        // Decrypt the message
        BigInteger decryptedMessage = rsa.decrypt(encryptedMessage);
        System.out.println("Decrypted Message: " + decryptedMessage);

        scanner.close();
    }
}
