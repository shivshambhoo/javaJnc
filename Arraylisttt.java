import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Arraylisttt {
    public static void main(String[] args) {
        // int marks[] = new int[5]; // fixed size arrays 
        // marks[5] =90;

        ArrayList<Integer>  list = new ArrayList<>(1000);
        list.add(90);
        list.add(60);
        list.add(70);
        list.add(40);
        list.add(10);
        // for(int i=1; i<=9; i++ ){
        //     list.add(i, 80);
        // }
        // add method id used to add new elements in arraylist
        // list.add(1, 40);
        // System.out.println(list.size());
        // remove method is used to delete the element from arraylist 
        // list.remove(1);
        // System.out.print(list+" ");
        // System.out.println(list.size());
        // System.out.println(list.isEmpty());
        // System.out.println(list.contains(9));
        // System.out.println(list.get(0));
        // list.set(0,60);
        // System.out.println(list.get(0));
        // list.clear();
        // System.out.println(list);
    
        // for(int i =0; i<list.size(); i++){
        //     System.out.print(list.get(i)+" ");
        // }
        // System.out.println();
        for(int it: list){
            System.out.print(it+" ");
        }

        
       Collections.sort(list,Collections.reverseOrder());
       System.out.println();
        for(int it: list){
            System.out.print(it+" ");
        }
    }
}
