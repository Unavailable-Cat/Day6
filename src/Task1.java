
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Task1 {
    public static void main(String[] args) {
        Set<Integer> set=new HashSet<>();
        List<Integer>list=new ArrayList<>();

        set.add(10);
        set.add(20);
        set.add(30);
        set.add(40);
        set.add(50);
        set.add(60);
        set.add(70);
        set.add(80);
        set.add(90);
        set.add(10);

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(60);
        list.add(70);
        list.add(80);
        list.add(90);
        list.add(10);

        System.out.println("added these to set:");
        System.out.println(list);
        System.out.println();
        System.out.println("set has elements:");
        System.out.println(set);

        //finding 12 and 80 in set
        System.out.println("set has 12: "+set.contains(12));
        System.out.println("set has 80: "+set.contains(80));

        //removing 70
        System.out.println(set);
        set.remove(70);
        System.out.println("removed 70, the final set is: ");
        System.out.println(set);

    }
}
