import java.util.ArrayList;

public class Arraylisttt {
    public static void main(String[] args) {
        // int marks[] = new int[5];
        // marks[5] =90;

        ArrayList<Integer>  list = new ArrayList<>();
        list.add(90);
        // for(int i=1; i<=9; i++ ){
        //     list.add(i, 80);
        // }

        // add method id used to add new elements in arraylist
        list.add(1, 40);


        // remove method is used to delete the element from arraylist 
        list.remove(1);
        // System.out.print(list+" ");
        System.out.println(list.size());
        System.out.println(list.isEmpty());
        System.out.println(list.contains(9));
        System.out.println(list.get(0));
        list.set(0,60);
        System.out.println(list.get(0));
        list.clear();
        System.out.println(list);


    }
}
