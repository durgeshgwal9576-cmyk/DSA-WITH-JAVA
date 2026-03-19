import java.util.*;
public class binomialcofficient {
    public static int factorial(int num){
        int f = 1;
        for (int i = 1 ; i<=num ; i++){
            f = f*i;

        }
        return f;
    }
    

    public static int bc(int n , int r){
        int nfact = factorial(n);
        int rfact = factorial(r);
        int nminusrfact = factorial(n-r);
        int bc = nfact/(rfact*nminusrfact);
        return bc;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();
        int bincoff = bc(n ,r);
        System.out.println("binomial cofficient of given number is" + " " + bincoff);

  }
}
