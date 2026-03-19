import java.util.*;
public class largestof2num {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int first_num = sc.nextInt();
        int second_num = sc.nextInt();
        
        if(first_num>second_num){
            System.out.println("first number is greater" + first_num);
        }
            else {
                System.out.println("second number is greater" + second_num);
            }
        
    }
}
