import java.util.Scanner;

public class PatternPrinting {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            
            for (int i = 0; i < n; i++) {
                System.out.print("*");
                if (i < n - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
            
            for (int i = 0; i < n; i++) {
                System.out.println("*");
            }
        }
        scanner.close();
    }
}
