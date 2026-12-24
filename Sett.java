import java.util.HashSet;
import java.util.Set;

public class Sett {

    public static void main(String[] args) {

        Set<Integer> set = new HashSet<>();
        set.add(20);
        set.add(90);
        set.add(30);
        set.add(60);
        set.add(10);
        // System.out.println(set.add(10));
        // System.out.println(set.add(10));
        // System.out.println(set);
        // System.out.println(set.remove(20));
        // System.out.println(set.remove(20));

        // System.out.println(set.contains(50));
        // System.out.println(set);

        // System.out.println(set.size());
        // System.out.println(set.isEmpty());
        set.clear();
        System.out.println(set);
        for(int s:set){
            System.out.print(s+" ");
        }
    }

}
