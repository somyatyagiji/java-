import java.util.Arrays;
class ArrayClassJi{
    public static void main(String[]args){
        Integer []Myarray={2,44,67,22,35,11,21,9,45,742};
        Arrays.sort(Myarray);
        for(int i: Myarray){
            System.out.println(i);
        }
        int Index=Arrays.binarySearch(Myarray,35);
    }
}

// HERE IS ALSO THE COLLECTION CALSS WHICH PROVIDE VAIOUS FUNCTION AS  * Collection.Min(element)
                                                               //      * Collection.Max(element)
                                                               //      * Collection sort ke liye bhi 
                                                               //      * Collection.Frequency(List, that no.)
