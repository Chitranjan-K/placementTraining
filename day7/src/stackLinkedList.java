public class stackLinkedList {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }


    }
    static Node top=null;
    static int len=0;

    static void push(int val){
        Node n=new Node(val);
        n.next=top;
        top=n;
        len++;

    }

    static void pop(){
        if(top==null){
            System.out.println("empty stack");
            return;
        }

        System.out.println("data popped: "+top.data);
        top=top.next;
        len--;
    }

    static Node peek(){
        return top;
    }

    static void display(){
        Node temp=top;
        while(temp!=null){
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }
        System.out.println("null");

    }

    public static void main(String[] args){
        push(10);
        push(20);
        push(30);
        display();
        pop();
        display();


    }



}
