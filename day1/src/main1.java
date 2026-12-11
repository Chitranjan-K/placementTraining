import java.util.Scanner;
import java.util.Arrays;
public class main1 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[] num=new int[size];
        for(int i=0;i<size;i++){
            System.out.print("enter the "+i+"st element");
            num[i]=sc.nextInt();
        }
        for(int number:num){
            System.out.print(number+" ");
        }
    }

}
