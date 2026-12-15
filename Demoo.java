import java.util.ArrayList;
import java.util.List;

public class Demoo {

    public static void main(String[] args) {
        List<Integer>  list = new ArrayList<>();
        list.add(10);
        list.add(80);
        list.add(10);
        list.add(70);
        list.add(null);
        list.set(4, 100);
        // System.out.println(list.contains(80));
    //     list.get(1);
    //      System.out.println(list.get(1));
    //     list.remove(1);
    //     System.out.println(list.get(1));
    //    System.out.println( list.size());
    //    list.clear();
    //    System.out.println(list);


    // traversal on list 

    for(int i=0; i<list.size(); i++){
        System.out.print(list.get(i)+" ");
    }

    for(Integer val: list ){
        System.out.print(val+" ");
    }

    }
    
}
