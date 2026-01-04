import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Enter two numbers:");
            int x = sc.nextInt();
            int y = sc.nextInt();

            int z = x / y;
            System.out.println("Result: " + z);
        } catch (ArithmeticException e) {
            System.out.println("Exception is: " + e.toString());
        } finally {
            System.out.println("It will execute anyway");
            System.out.println("End of the program");
        }
        sc.close(); 
    }
}
