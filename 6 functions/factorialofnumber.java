import java.util.*;
public class factorialofnumber {

    public static int factorial(int n){
        int f = 1;
        for (int i = 1 ; i<=n ; i++){
            f = f*i;
        }
        return f ;
        }

    
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("enter a number :");
        int num = sc.nextInt();
        int fact = factorial(num);
        System.out.println(fact);

    }
}
