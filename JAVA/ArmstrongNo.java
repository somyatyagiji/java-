import java.util.Scanner;

class ArmstrongNo{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int a =sc.nextInt();
        int b =sc.nextInt();
        // int temp=a;
        int r;

        for (int i=a;i<=b;i++){
             
             int num =i;
             int sum=0;

         while(num>0){
             r=num%10;
            sum=sum+(r*r*r);
           num = num/10;

         }
         if(sum==i){
            System.out.println(sum);
         }
         
    }
    sc.close();
}}