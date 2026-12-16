public class reversenum {
    public static int reverse(int n){
        int rev=0;
        int ld;
        while(n>0){
            ld=n%10;
            rev=rev*10+ld;
            n=n/10;

        }
        return rev;
    }
    public static void main(String[] args) {
        int n=1234567;
        System.out.println(reverse(n));

    }
    
}
