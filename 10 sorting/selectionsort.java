import java.util.Arrays;
public class selectionsort {
    public static void selectionsort(int arr[]){
        
        for (int i = 0; i<arr.length-1;i++){
            int min_position = i;
            for(int j=i+1 ;j< arr.length; j++){
                if(arr[min_position]>arr[j]){
                    min_position = j;
                }
            }
            int temp = arr[min_position];
            arr[min_position] = arr[i];
            arr[i] = temp;
        }
    }
    public static void main(String[] args) {
       int arr[] = {5,4,1,3,2,1};
       selectionsort(arr);
       System.out.println(Arrays.toString(arr));

    }
}
