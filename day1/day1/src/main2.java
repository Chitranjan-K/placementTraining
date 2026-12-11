import java.util.Arrays;

public class main2 {
    public static void main(String[] args){
        int [] num1={10,20,30};
        int [] num2=num1;
        num1[0]=40;
        System.out.println(Arrays.toString(num1));
        System.out.println(Arrays.toString(num2));
    }

}
