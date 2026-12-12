import java.util.ArrayList;
import java.util.Arrays;

public class wrapper {
    public static void main(String[] args) {

        ArrayList<Integer> a = new ArrayList<>();
        a.add(10);
        a.add(30);
        a.add(20);
        a.add(70);
        a.add(2,40);
        a.add(0,5);
        a.set(0,90);
        //a.retainAll(Arrays.asList(10,20));
        //System.out.println();
        //System.out.println(a.contains(10));
        //System.out.println(a.get(0));
        //a.removeAll(Arrays.asList(20));
        //a.clear();
        //a.addAll(Arrays.asList(1,2,3));
        System.out.println(a);
    }

}
