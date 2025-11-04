
import java.util.Scanner;
class StrongJi{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n;
        int result=0;
        int fac=1;
        while(n!=0){
            int rem=n%10;
            for(int i=1;i<=rem;i++){
                fac=fac*i;
            }
            result=result+fac;
            fac=1;
            n=n/10;
        }
       if(result==temp){
        System.out.println(" the no. is strong no.");
       }else{
        System.out.println(" no");
       }
    }

}