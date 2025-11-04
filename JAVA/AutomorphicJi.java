import java.util.Scanner;
class AutomorphicJi{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int squ=num*num;
        if(squ%10==num%10){
            System.out.println(" the no. is yes");
        }else{
            System.out.println("no");
        }
    }
}