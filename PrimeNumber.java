public class PrimeNumber{
    public static void main(String[] args){
        int num=20;
        int count1=0;
        for (int i=2;i<=num;i++){
            int count=0;
            for(int j=2;j<=i;j++){
                if(i%j==0){
                    count+=1;
                    
                }
            }
            
            if(count==1){
                System.out.print(i+" ");
                count1+=1;
            }
        }
        System.out.println();
        System.out.println("The total prime numbers are: "+count1);
    }
}