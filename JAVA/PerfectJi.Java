
import java.util.Scanner;
class PerfectJi{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int num =sc.nextInt();
        int temp=num;
        int sum=0;
        for(int i=1;i<num;i++){
            if(num%i==0){
                sum=sum+i;
            }

        }
        if(sum==temp ){
            System.out.println(" the no. is perfect no.");
        }else{
            System.out.println(" no");
        }
    }
}