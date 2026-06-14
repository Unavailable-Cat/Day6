import java.util.TreeSet;

public class Task3 {
    public static void main(String[] args) {
        TreeSet<Integer> treeSet=new TreeSet<>();

        treeSet.add(45);
        treeSet.add(12);
        treeSet.add(78);
        treeSet.add(23);
        treeSet.add(5);
        treeSet.add(91);
        treeSet.add(34);
        treeSet.add(67);
        treeSet.add(19);
        treeSet.add(56);

        System.out.println("the set contains: ");
        System.out.println(treeSet);

        System.out.println("the first number is "+ treeSet.getFirst());
        System.out.println("the last number is "+ treeSet.getLast());

        System.out.println("finding elements greater than 50:");
        System.out.println(treeSet.stream().filter(i -> {
            if (i > 50) {
                return true;
            }
            return false;
        }).toList());

        System.out.println("now printing  elements less than 40:");
        System.out.println(treeSet.stream().filter(i->{
            if (i<40)
                return true;
            return false;
        }).toList());

        System.out.println("removing 23 from set, the new set is: ");
        treeSet.remove(23);
        System.out.println(treeSet);

    }
}
