import java.util.Arrays;
public class secondlargestelement {
    public static int getsecondlargest(int arr[]){
        
        Arrays.sort(arr);

        int n = arr.length;

        for(int i = n-2 ; i>=0 ;i--){
            if(arr[i] != arr[n-1]){
                return arr[i];
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int arr[] = {2,4,6,8,34,76,13,76};
       System.out.print(getsecondlargest(arr));
    }
}