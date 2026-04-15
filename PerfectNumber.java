public class PerfectNumber{
    public static void main(String[] args){
        int num=8;
        int is_valid=num;
        int total=0;
        for(int i=1;i<num;i++){
            if(num%i==0){
                total+=i;
            }
        }
        if (total==is_valid){
            System.out.println("Perfect Number");
        }
        else{
            System.out.println("Not a Perfect Number");
        }
    }
}