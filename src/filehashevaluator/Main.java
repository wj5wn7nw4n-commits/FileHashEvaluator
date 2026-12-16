package filehashevaluator;

import java.nio.file.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            if (args.length == 0) System.out.print("Путь к файлу: ");
            String file = args.length > 0 ? args[0] : new Scanner(System.in).nextLine();
            String alg = args.length > 1 ? args[1] : "SHA-256";
            System.out.println(alg + ": " + FileHashEvaluator.digest(Path.of(file), alg));
        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            System.exit(1);
        }
    }
}
