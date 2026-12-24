import java.util.LinkedList;


// class Node{
//     int data;   // 20 , 30, 40
//     Node next;
// }

public class Linkedlisttt {
    public static void main(String[] args) {

        // Node node1 = new Node();
        // node1.data= 20;
        // node1.next=null;

        // Node node2 = new Node();
        // node2.data= 30;
        // node2.next = node1;
        LinkedList<Integer> li = new LinkedList<>();
        li.add(10);
        li.add(20);
        li.add(30);
        li.addLast(90);
        li.addFirst(80);
        li.push(100);
        // System.out.println(li.get(0));
        // System.out.println(li);
        // li.clear();
        // System.out.println(li);
        // li.remove(1);
        // System.out.println(li);
        // li.removeFirst();
        // System.out.println(li);
        // li.removeLast();
        // System.out.println(li);
        // li.add(1, 2000);
        // System.out.println(li);

        // for(int i=0; i<li.size(); i++){
        //     System.out.print(li.get(i)+" ");
        // }
       System.out.println( li.isEmpty());
    
       
    }
}
