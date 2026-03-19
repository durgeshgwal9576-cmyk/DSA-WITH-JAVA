import java.util.*;
public class productofaandb {

    public static int multiply(int num1 ,int num2){
        int calculate = num1 * num2;
        return calculate;


    }
    public static void main (String [] args){
        Scanner sc = new Scanner (System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int p = multiply (a ,b);
        System.out.println(p);

    }
}
