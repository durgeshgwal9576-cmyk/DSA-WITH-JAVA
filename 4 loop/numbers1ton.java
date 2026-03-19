import java.util.*;
public class numbers1ton {
    public static void main(String[] args) {
         
        Scanner sc = new Scanner (System.in);
       System.out.println("enter a number :");
        int n = sc.nextInt();
        
        int counter = 1;
        while (counter<=n){
            System.out.println(counter);
            counter++;
        }

    }
}
