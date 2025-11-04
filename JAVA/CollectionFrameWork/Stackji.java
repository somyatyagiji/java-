import java.util.Stack;

class Stackji{
public static void main(String[]args){
    Stack<String> Animal=new Stack<>();
    Animal.push("cat");
    Animal.push("dog");
    Animal.push("lion");
    Animal.push("tiger");
    System.out.println(Animal);
  System.out.println(Animal.peek());
  Animal.pop();
      System.out.println(Animal);
}
}