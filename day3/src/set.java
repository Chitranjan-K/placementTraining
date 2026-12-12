import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class set {
    public static void main(String [] args){
        Set<Integer> s=new HashSet<>();
        s.add(10);
        s.add(20);
        s.add(30);
        s.addAll(Arrays.asList(10,40,50,24));
        //s.remove(24);
        //System.out.println(s.isEmpty());
        //System.out.println(s.contains(10));
        //s.clear();
        System.out.println(s);
        
    }

}
