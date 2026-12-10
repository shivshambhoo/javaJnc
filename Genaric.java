import java.util.ArrayList;

public class Genaric {

    public static void main(String[] args) {
        // int arr[] = new int[5];
        ArrayList<String> list = new ArrayList<>();
        list.add("Helloo");
        // list.add(90);
        // list.add(9.8);

        // Object obj = list.get(0);
        //  Object obj1 = list.get(1);
        // System.out.println(obj);
        // System.out.println(obj1);
        String str =(String)list.get(0);
         String str2 =(String)list.get(1);
        System.out.println(str);
        System.out.println(str2);
    }
    
}
