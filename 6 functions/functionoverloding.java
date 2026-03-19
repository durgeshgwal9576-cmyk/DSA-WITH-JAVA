import java.util.*;

public class functionoverloding {

    
    public static int sum(int a, int b) {
        return a + b;
    }

    
    public static float sum(float a, float b) {
        return a + b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter two integers: ");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        System.out.println("Sum of integers: " + sum(n1, n2));

        System.out.print("Enter two floats (e.g., 4.5 2.1): ");
        float f1 = sc.nextFloat();
        float f2 = sc.nextFloat();
        System.out.println("Sum of floats: " + sum(f1, f2));

        sc.close();
    }
}