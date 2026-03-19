public class trappingrainwater {
    public static int trappedwater(int height[]){
        int n = height.length;
        int trappedwaterlevel = 0;
        // calculate left -max boundary array
        int leftmax[] = new int[height.length];
        leftmax[0] = height[0];
        for(int i=1 ; i<n ; i++){
            leftmax[i] = Math.max(height[i] , leftmax[i-1]);
        }

        // calculate right -max boundary array
        int rightmax[] = new int[n];
        rightmax[n-1] = height[n-1];
        
        for(int i=n-2 ; i>=0; i--){
            rightmax[i] = Math.max(height[i] , rightmax[i+1]);
        }

        // loop
        for(int i =0 ; i<n ; i++){
           int waterlevel = Math.min(leftmax[i] , rightmax[i]);
            trappedwaterlevel += waterlevel - height[i];
        }
        return trappedwaterlevel;
        // water level = min(leftmax boundry , rightmax boundary)
        // trappped  water = waterlevel - height[i]
    }
    public static void main(String[] args) {
        int height[] = {4,2,0,6,3,2,5};
        System.out.println(trappedwater(height));
    }
}
