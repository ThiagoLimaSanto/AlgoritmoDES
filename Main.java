import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        FullDES FullDES = new FullDES();
        Scanner scan = new Scanner(System.in);
        System.out.println("Digite o texto a ser criptografado (até 8 caracteres): ");
        String input = scan.nextLine();

        byte[] plaintext = new byte[8];
        byte[] inputBytes = input.getBytes();
        for (int i = 0; i < 8; i++) {
            if (i < inputBytes.length) {
                plaintext[i] = inputBytes[i];
            } else {
                plaintext[i] = 0;
            }
        }

        byte[] key = "12345678".getBytes(); // chave 8 bytes

        // Criptografia
        byte[] encrypted = FullDES.encrypt(plaintext, key);
        System.out.println("Texto original: " + Arrays.toString(plaintext));
        System.out.println("Texto criptografado: " + Arrays.toString(encrypted));

        // Descriptografia
        byte[] decrypted = FullDES.decrypt(encrypted, key);
        System.out.println("Texto descriptografado: " + new String(decrypted));

        scan.close();
    }
}