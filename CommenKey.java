
import java.util.HashMap;
import java.util.Set;

public class CommenKey 
{
    
    public static void main(String[] args) 
    {
        
        HashMap<Integer,String> map1 = new HashMap<>();

        map1.put(11, "Pawan");
        map1.put(12, "Tushar");
        map1.put(13, "Shubham");
        map1.put(14, "Pranav");

        System.out.println(map1);
        HashMap<Integer,String> map2 = new HashMap<>();
        map2.put(13, "Shubham");
        map2.put(15, "Pranav");
        map2.put(10, "Vikas");
        map2.put(11, "Rahul");

        Set<Integer> set = map1.keySet();
        set.retainAll(map2.keySet());
       
        System.out.println("Commen Key :"+set);
    
       
    }
}
