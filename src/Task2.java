
import java.util.LinkedHashSet;
import java.util.Set;

public class Task2 {
    public static void main(String[] args) {
        Set<String> linkedset=new LinkedHashSet<>();

        System.out.println("added Sanket, Pyucsh, Raj, Samarth, Jay, Ansh, Sonu, Mayank");
        linkedset.add("Sanket");
        linkedset.add("Pyucsh");
        linkedset.add("Raj");
        linkedset.add("Samarth");
        linkedset.add("Jay");
        linkedset.add("Ansh");
        linkedset.add("Sonu");
        linkedset.add("Mayank");

        System.out.println("the set contains "+ linkedset);

        System.out.println("Adding Raj Again");
        linkedset.add("Raj");
        System.out.println("the new set is "+ linkedset);

        System.out.println("added the names in order as :Sanket, Pyucsh, Raj, Samarth, Jay, Ansh, Sonu, Mayank");
        System.out.println("the set has the names in order as: "+linkedset);

        System.out.println("removing Ansh the new set is");
        linkedset.remove("Ansh");
        System.out.println(linkedset);

        System.out.println("verifying if set contains Jay: "+ linkedset.contains("Jay"));

    }
}
