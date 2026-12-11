import java.util.*;

import static java.util.Arrays.setAll;

public class Linkedlist {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(3,40);
        //System.out.println(list.getFirst());
        //System.out.println(list.getLast());
        //list.set(3,24);
        //list.clear();
        //list.removeAll(Arrays.asList(20,30));
        //list.set(0,50);
        System.out.println(list);

    }
}
