import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== DEMO CHAT ===");
        ChatDemo.run();

        System.out.println("\n=== DEMO BOLT ===");
        Scanner sc = new Scanner(System.in);
        BoltDemo.run(sc);
        sc.close();
    }
}