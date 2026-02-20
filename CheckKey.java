import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class CheckKey 
{
    
    public static void main(String[] args) 
    {
        
        Scanner sc = new Scanner(System.in);

         HashMap<Integer,String> map = new HashMap<>();
        map.put(11, "Pawan");
        map.put(12, "Tushar");
        map.put(13, "Shubham");
        map.put(14, "Pranav");
        map.put(15, "Vikas");
        map.put(16, "Rahul");

        System.out.println("Search a Key : ");
        int searchKey = sc.nextInt();

            if(map.containsKey(searchKey))
                System.out.println("Key are matche ");
            else
                System.out.println("Not Found ");
    
    }
}
