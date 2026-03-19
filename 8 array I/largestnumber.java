import java.util.*;
public class largestnumber {
    public static int largest(int num[] ){
        int lar = Integer.MIN_VALUE ;
        for(int i =0 ;i<num.length ; i++){
            if(num[i]>lar){
                lar = num[i];
            }
            else{
                lar=lar;
            }
            
        }
        return lar;
    }
    public static void main(String[] args) {
        int number[] = {1,2,6,38,49,5};
        int max = largest(number);
        System.out.println("largest number is :" + " " + max);
    }
    
}
