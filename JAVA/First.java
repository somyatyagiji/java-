import java.util.Scanner;

class First{
    public static void main (String []args){
      Scanner sc = new Scanner(System.in);
      int x=sc.nextInt();
      int y=sc.nextInt();
      int rev=0;
      int a;
    
      while(x>0){
      a=x%10;
      rev=rev*10+a;
      x=x/10; }
      System.out.println(rev);

      if (  rev == y){
        System.out.println(" the no. is palidrome of x :");
      }else{
        System.out.println(" not:");
      }
      }
      }