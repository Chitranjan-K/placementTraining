import java.util.Arrays;
import java.util.Scanner;
public class main5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size");
        int size = sc.nextInt();
        int[] num = new int[size];
        int product = 1;
        for (int i = 0; i < size; i++) {
            System.out.print("enter the " + i + "st element");
            num[i] = sc.nextInt();
            product *= num[i];
        }
        System.out.println(product);
    }
}