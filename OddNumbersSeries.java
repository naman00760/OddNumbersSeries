import java.util.Scanner;

public class OddNumbersSeries {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a positive integer (n): ");
        int n = scanner.nextInt();
        
        if (n <= 0) {
            System.out.println("Please enter a positive integer.");
            scanner.close();
            return;
        }
        
        for (int i = 1; i <= n; i++) {
            int oddNumber = 2 * i - 1;
            System.out.print(oddNumber);
            if (i < n) {
                System.out.print(", ");
            }
        }
        
        System.out.println(); 
        scanner.close();
    }
}
