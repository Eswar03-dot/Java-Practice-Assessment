public class reverseinteger{
    public static void main(String[] args) {
        int num=2147483647;
        int rev=0;
        while(num>0){
            int unit_digit=num%10;
            num/=10;
            if (rev>Integer.MAX_VALUE/10 || rev<Integer.MIN_VALUE/10){
                System.out.println(0);
                return;
            }
            rev=rev*10+unit_digit;
        }
        System.out.print(rev);
    }
}