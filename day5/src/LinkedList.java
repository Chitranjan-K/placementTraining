public class LinkedList {
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
        }

    }

    public static void main(String[] args){
        Node node1=new Node(10);
        Node node2=new Node(20);
        Node node3=new Node(30);
        node1.next=node2;
        node2.next=node3;
        node3.next=null;

        System.out.println(node1.data+"->"+node2.data+"->"+ node3.data);


    }



}
