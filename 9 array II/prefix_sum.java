public class prefix_sum {
    
    public static void max_sub_array_sum(int number[]){
        int current_sum = 0;
        int max_sum = Integer.MIN_VALUE;
        int prefix[] = new int[number.length];
        prefix[0] = number[0];

        for(int i=1 ; i<number.length ; i++){
            prefix [i] = prefix[i-1] + number[i];
        }
        for(int i=0 ; i<number.length;i++){
            int start = i;
            for(int j=i ; j<number.length ; j++){
                int end = j;
                current_sum= start ==0 ?prefix[end] :prefix[end] - prefix[start-1];
                // for(int k = start ; k<=end ; k++){
                //     current_sum = current_sum +number[k] ;
                    
                //     }
                    System.out.println(current_sum);
            if(current_sum>max_sum){
                    max_sum = current_sum;
                }
             
            }
            
        }
        System.out.println("max sum : "+max_sum);
    }
    public static void main (String [] args){
        int numbers[] = {2,4,6,8,10};
        max_sub_array_sum(numbers);
    }

}
