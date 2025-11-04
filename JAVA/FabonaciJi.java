class FabonaciJi{
    public static void main(String[]args){
        int num=5;
       int a=0;
        int b=1;
   int nt ;
   for(int i=0;i<num;i++){
      nt=a+b;
      a=b;
      b=nt;
      System.out.println(nt);
   }
       
    }
}