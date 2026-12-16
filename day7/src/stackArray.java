import java.util.Stack;
import java.util.Arrays;
public class stackArray {
    static void reverse(int[] a) {
        Stack<Integer> s = new Stack<>();
        for (int n : a) s.push(n);
        for(int i=0;i<a.length;i++) {
            a[i]=s.pop();
        }

        System.out.println(Arrays.toString(a));
    }


    public static void main(String[] args) {
        reverse(new int[]{1, 2, 3});
    }
}
