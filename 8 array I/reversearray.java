public class reversearray {

    public static void revarray(int number[]){
        int start = 0;
        int end = number.length-1 ;
        while(start<end){
            int temp = number[start];
            number [start]= number[end];
            number[end] = temp;
            start++;
            end--;
        }

    }
    public static void main(String[] args) {
        int num[] = {1,3,5,7,9,2,3,4,7};
       revarray(num);
       for(int i=0 ; i<num.length ; i++){
        System.out.print(num[i] + " ");
       }

    }
}
