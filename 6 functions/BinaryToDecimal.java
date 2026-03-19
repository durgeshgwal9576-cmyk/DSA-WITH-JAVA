public class BinaryToDecimal {
    public static void btd(int n){
        int dec = 0;
        int mynum = n;
        int pow = 0;
        while(n>0){
            
            int ld = n%10;
            dec = dec + (ld*(int)Math.pow(2,pow));
            pow++;
            n = n/10;
        }
        System.out.println("decimal of " + mynum + " =" + dec );
        }
        public static void main(String [] args){
            btd(1111);
        }

    }

