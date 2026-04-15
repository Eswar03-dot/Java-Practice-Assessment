public class StrongNumber{
    public static void main(String[] args) {
        int num=145;
        int is_valid=num;
        int total=0;
        while(num>0){
            int unit_total=1;
            int unit_digit=num%10;
            num/=10;
            for(int i=1;i<=unit_digit;i++){
                unit_total*=i;
            }
            total+=unit_total;
        }
        if (is_valid == total){
            System.out.println("Strong Number");
        }
        else{
            System.out.println("Not a Strong Number");
        }
    }
}