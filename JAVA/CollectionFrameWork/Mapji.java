import java.util.Map;
import java.util.HashMap;
class Mapji{
    public static void main(String[]args){
        Map<String , Integer> Nu=new HashMap<>();
        Nu.put("one",1);
         Nu.put("two",2);
          Nu.put("three",3);
            // Nu.put("three",34);  // upgrade the value atomaticaly
            Nu.putIfAbsent("two" , 26);
          System.out.println(Nu);

          for(Map.Entry<String , Integer> e: Nu.entrySet()){
            System.out.println(e);
               System.out.println(e.getKey());
                  System.out.println(e.getValue());

          }
          for(String key: Nu.keySet()){
            System.out.println(key);
          }
          for(Integer value: Nu.values()){
            System.out.println(value);
          }
    }
}