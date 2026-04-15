public class ArmstrongNumber{
    public static void main(String[] args) {
        int num=153;
        int is_Valid=num;
        int total=0;
        while(num>0){
            int unit_digit=num%10;
            num=num/10;
            int one=unit_digit*unit_digit*unit_digit;
            total+=one;
        } 
        if (total==is_Valid){
            System.out.println("Armstrong Number");
        }
        else{
            System.out.println("Not an Armstrong Number");
        }
    }
}