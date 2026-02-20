import java.util.HashMap;
import java.util.Scanner;

public class RemoveKey 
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
          System.out.println(map);

        System.out.println("Enter the Key : ");
        int key = sc.nextInt();
        map.remove(key);

        System.out.println(map);
        
    }
}
