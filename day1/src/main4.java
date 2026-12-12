import java.util.Arrays;
import java.util.Scanner;

public class main4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size");
        int size = sc.nextInt();
        int[] num = new int[size];
        double sum = 0;
        for (int i = 0; i < size; i++) {
            System.out.print("enter the " + i + "st element");
            num[i] = sc.nextInt();
            sum += num[i];
        }
        int even=0;
        int odd=0;
        int zero=0;
        for(int number:num){
            if(number%2==0){
                even++;
            }
            else if(number%2!=0){
                odd++;
            }
            else{

            }
        }
    }
}
