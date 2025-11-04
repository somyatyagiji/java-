//  SET ARE OF MANY TYPES AND FIRST WE KNOW ABOUT THE HASH SET ****   

// HASH SET -- IT  IS THE TYPE OF SET WHERE THE DUPLICATE ELEMNET ARE NOT ALLOW AND AND IT PRINT THE ELEMENT IN THE RAMDOM ORDER 
// FUNCTION CAN BE PERFORM ---- a. add 
                        //      b. remove
                        //      c. contain ( give true and false value )
                        //      d. clear
                        //      e. isEmpty  ( give true and false value )
                        //      f. size     (tel the size of the set )

                        //   TIME COMPLEXCITY IS (big O 1)


//    LINKED HASH SET ---- DUPLICATE ELEMENT ARE NOT ALLOW BUT ELEMENTS ARE ARRANGE IN THE SAME SEQUENCE AS YOU ADD IN THE CODE MENAS THE SAME PROPERTY OF THE LINKEDlIST 
//    FUNCTION ARE SAME AS THE HASH SET




//    TREE SET --- HERE THE SET PROPERTY IS FOLLWED BUT CHANGES IS THE THE ELEMENTS ARE ARRANGE IN FROM BINARY SEARCH TREE IN SORTED FORM
//    FUNCTION ARE SAME 
//    TIME COMPLEXCITY IS  (big O Log N)

Class Setji{
    public static void main(String[]args){
        Set<Integer> se=new HashSet<>();
          Set<Integer> se=new LinkedHashSet<>();
            Set<Integer> se=new TreeSet<>();
            se.add();
            se.remove();
            se.isEmpty();
            se.clear();
            
    }
}