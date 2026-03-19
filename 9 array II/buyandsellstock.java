public class buyandsellstock {
    public static int stockprofit(int price[]){
        int buy_price = Integer.MAX_VALUE;
        int maxprofit = 0;
        int n = price.length;

        for(int i=0 ; i < n ; i++){
           if(buy_price<price[i]){
            int profit = price[i] - buy_price; 
            maxprofit = Math.max(maxprofit , profit);
           }
           else{
            buy_price = price[i];
           }
        }
        return maxprofit;
    }
    public static void main(String[] args) {
        int price[] = {7,1,5,3,6,4};
        System.out.println(stockprofit(price));
    }
}
