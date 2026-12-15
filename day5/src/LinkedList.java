public class LinkedList {
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
        }

    }

    public static void main(String[] args){
        //Node node1=new Node(10);
        //Node node2=new Node(20);
        //Node node3=new Node(30);
        //node1.next=node2;
        //node2.next=node3;
        //node3.next=null;
        //System.out.println(node1.data+"->"+node2.data+"->"+ node3.data);
        Node head=build(10,20,30,40);





    }
    static Node build(int...values){
        Node head=null,tail=null;
        for(int value:values){
            Node node=new Node(value);
            if(head==null) head=node;
            else{tail.next=node;}
        }
        return head;
    }

    static void display(Node head){
        if(head==null){
            System.out.println("empty");
        }
        Node cur=head;
        do{
            System.out.println(cur.data+"->");
            cur=cur.next;
        }while(cur!=null);
        System.out.println();
    }

    static void count(Node head){
        int count =0;
        if(head==null){
            System.out.println("empty");
        }
        Node cur=head;
        do{
            count++;
            System.out.println(cur.data+"->");
            cur=cur.next;
        }while(cur!=null);
        System.out.println("size of Linked List:"+count);
    }





}
