import java.util.Arrays;

public class stack {
    static int[] stack=new int[100];
    static int top=-1;
    static void push(int value){
        if(top<stack.length-1){
            stack[++top]=value;
        }
    }
    static void pop(){
        if(top>0){
            stack[top]=0;
            top--;
        }
    }

    static int peek(){
        return stack[top];
    }

    public static void main(String[] args){
        push(10);
        for(int number:stack){
            System.out.print(number+" ");
        }
        System.out.println();
        push(20);
        for(int number:stack){
            System.out.print(number+" ");
        }
        System.out.println();
        push(30);
        for(int number:stack){
            System.out.print(number+" ");
        }
        System.out.println();
        pop();
        for(int number:stack){
            System.out.print(number+" ");
        }
        System.out.println();
        System.out.println(peek());
    }

}
