import java.util.Arrays;
public class Main {
    public static void main(String[] args){
        int [] num={10,24,9,13};
        for(int i=0;i<num.length;i++){
            num[i]= (int) Math.pow(num[i],2);
        }
        for(int numb:num){
            System.out.print(numb+" ");
        }
    }

}
