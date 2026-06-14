
import java.util.HashMap;
import java.util.Map;

public class Task4 {
    public static void main(String[] args) {
        Map<Integer,String> map=new HashMap<>();


        map.put(101, "Sanket");
        map.put(102, "Rahul");
        map.put(103, "Amit");
        map.put(104, "Priya");
        map.put(105, "Neha");
        map.put(106, "Vikram");
        map.put(107, "Anjali");
        map.put(108, "Rohit");
        map.put(109, "Karan");
        map.put(110, "Pooja");

        System.out.println(map);

        System.out.println("searching employee with id 105, found: "+map.get(105));

        System.out.println("updating Vikram name to Vansh the new records are: ");
        map.put(106,"Vansh");
        System.out.println(map);

        System.out.println("removing rohit from the records, the new records are:");
        map.remove(108);
        System.out.println(map);

        System.out.println("checking for employee with id 103 "+ (map.containsKey(103)?"found "+map.get(103):"not found"));
        System.out.println("checking for employee with id 108 "+ (map.containsKey(108)?"found "+map.get(108):"not found"));

        System.out.println("checking if Aman exists in records "+ (map.containsValue("Aman")?"found":"not found"));
        System.out.println("checking if Karan exists in records "+ (map.containsValue("Karan")?"found":"not found"));
    }
}
