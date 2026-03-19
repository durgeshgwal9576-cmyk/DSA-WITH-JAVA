public class Inverted_Halfpyramid_numbers {
   public static void IHP_num(int n){
    for(int i = 1; i<=n ; i++){
        for(int j =1; j<=n-i+1 ; j++){
            System.out.print(j + " ");
        }
        System.out.println();
    }
}
    public static void main (String[] args){
        IHP_num(9);
    }

}
