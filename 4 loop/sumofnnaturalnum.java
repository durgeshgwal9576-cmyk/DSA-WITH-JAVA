import java.util.*;
public class sumofnnaturalnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("enter a natural number");
        int n = sc.nextInt();
        int sum = 0;
        int i = 1;
        while(i<=n){
            sum = sum+i;
            System.out.println(sum);
            i++;
        }

    }
}
