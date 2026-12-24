import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Sett {

    public static void main(String[] args) {

        // Set<Integer> set = new HashSet<>();
        // set.add(20);
        // set.add(90);
        // set.add(30);
        // set.add(60);
        // set.add(10);
        // System.out.println(set.add(10));
        // System.out.println(set.add(10));
        // System.out.println(set);
        // System.out.println(set.remove(20));
        // System.out.println(set.remove(20));

        // System.out.println(set.contains(50));
        // System.out.println(set);

        // System.out.println(set.size());
        // System.out.println(set.isEmpty());
        // set.clear();
        // System.out.println(set);
        // for(int s:set){
        // System.out.print(s+" ");
        // }

        // Set<Integer> a = new HashSet<>();
        // a.add(20);
        // a.add(10);
        // a.add(30);
        // a.add(40);

        Set<Integer> b = new HashSet<>();
        b.add(90);
        b.add(80);
        b.add(70);
        b.add(40);
        System.out.println(b);

        // Set<Integer> union = new HashSet<>(a);
        // union.addAll(b);
        // System.out.println(union);

        Set<Integer> linkedHash = new LinkedHashSet<>();
        linkedHash.add(90);
        linkedHash.add(80);
        linkedHash.add(100);
        linkedHash.add(70);
        System.out.println(linkedHash);

    }

}
