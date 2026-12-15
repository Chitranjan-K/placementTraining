
public class LinkedList {
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        Node head = build(1,2,3,5,4);
        sum(head);
        oddEvenSum(head);
        max(head);
        min(head);
    }

    static Node build(int... values) {
        Node head = null, tail = null;

        for (int value : values) {
            Node node = new Node(value);

            if (head == null) {
                head = node;
                tail = node;
            } else {
                tail.next = node;
                tail = node;
            }
        }
        return head;
    }

    static void sum(Node head) {
        Node temp=head;
        int sum=0;

        while(temp!=null) {
            sum +=temp.data;
            temp=temp.next;
        }
        System.out.println("sum is: " + sum);
    }
    static void oddEvenSum(Node head) {
        Node temp=head;
        int Osum=0;
        int Esum=0;

        while(temp!=null) {
            if(temp.data%2==0){
                Esum +=temp.data;
            }
            else{
                Osum+=temp.data;
            }
            temp=temp.next;
        }
        System.out.println("odd sum is: " + Osum);
        System.out.println("even sum is: " + Esum);
    }
    static void  max(Node head){
        Node temp=head;
        int max=0;
        while(temp!=null){
            if(temp.data>max){
                max=temp.data;
            }
            temp=temp.next;
        }
        System.out.println("maximum is "+max);
    }
    static void min(Node head){
        Node temp=head;
        int min=head.data;
        while(temp!=null){
            if(temp.data<min){
                min=temp.data;
            }
            temp=temp.next;
        }
        System.out.println("minimum is "+min);
    }

}
