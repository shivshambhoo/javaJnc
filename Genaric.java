import java.util.ArrayList;
public class Genaric {

    public static void main(String[] args) {
        // int arr[] = new int[5]; 
        ArrayList<Integer> list = new ArrayList<>();
        list.add(100);
        list.add(90);
        // list.add(80.0);
        // String str =(String) list.get(0);
        // System.out.println(str);
        // String str2 =(String) list.get(1);
        // System.out.println(str2);
        Integer integer = list.get(0);
        System.out.println(integer);
    }
    
}
