public class DecimalToBinary {
    public static void dtb(int n){
        int rem=0;
        int pow=0;
        int bin=0;
       int dec = n;
        while(n>0){
            rem = n%2;
            bin = bin + rem*(int)Math.pow(10 , pow);
            pow++;
            n=n/2;
        }
        System.out.println("binary  form of " + dec + "=" + bin );
    }

    public static void main(String [] args){
        dtb(2796);
    }
}
