public class kadaan {
    public static void maxsubarraysum(int num[]){
        int maxsum = Integer.MIN_VALUE;
        int current_sum = 0;

        for(int i=0 ; i<num.length ;i++){
            current_sum += num[i];
            if(current_sum<0){
                current_sum = 0;
            }
            maxsum = Math.max(current_sum , maxsum);
        }
        System.out.print(maxsum);
    }
    public static void main(String[] args) {
        int number[] ={2,6,-1,5,-8,-2,-6,-7,-1};
        maxsubarraysum(number);
    }
}
