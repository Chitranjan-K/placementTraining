import java.util.Arrays;
import java.util.Vector;

public class vector {
    public static void main(String[] args) {
        Vector<Integer> v=new Vector<>();
        v.add(10);
        v.add(20);
        v.add(30);
        v.add(3,40);
        v.add(4,40);

        //System.out.println(v.get(0));
        //System.out.println(v.set(1,24));
        //v.remove(3);
        //v.remove(Arrays.asList(20,30));
        //System.out.println(v.contains(10));
        //System.out.println(v.indexOf(10));
        //System.out.println(v.lastIndexOf(40));
        //System.out.println(v.size());
        //System.out.println(v.isEmpty());
        //v.clear();
        //v.addAll(Arrays.asList(50,60,70));
        //v.removeAll(Arrays.asList(50,60,70));
        //v.retainAll(Arrays.asList(10));
        System.out.println(v);

    }
}
