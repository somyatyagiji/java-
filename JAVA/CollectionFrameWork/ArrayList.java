
import java.util.ArrayList;
import java.util.List;
class ArrayListDemo{
    public static void main(String []args){   // SYNTAX =  Arraylist<datatype>  name of list =new ArrayList<>();
        ArrayList<String> StudentName=new ArrayList<>();  // ArrayList have no fix size it change it size according to the requirement
        StudentName.add(" Somya Tyagiji");  // to  size is n+n/2 +1
        System.out.println(StudentName);
        StudentName.add("22");
        System.out.println(StudentName);
        StudentName.add(1 ,  " sharma ji");
         System.out.println(StudentName);


         List<String> TeacherName=new ArrayList<>();
         TeacherName.add("rani");
         TeacherName.add("ram");


         StudentName.addAll(TeacherName);
          System.out.println(StudentName);
        System.out.println(StudentName.get(3));
        StudentName.remove(3);
        // remove the string "22" (not the integer 22)
        StudentName.remove("22");
        StudentName.set(1,"Meenu ji");
        System.out.println(StudentName);
        System.out.println(StudentName.contains("15"));
for(int i=0;i<StudentName.size();i++){
    System.out.println(StudentName.get(i));
 }

 for(String s : StudentName ){
    System.out.println(s);
 }


    }

}