import java.util.ArrayList;

class Node{
    int data ;
    Node next;
    Node(int data1,Node next1){
        this.data=data1;
        this.next=next1;

    }
    Node(int data1){
        this.data=data1;
        this.next=null;

    }

}
public class Odd_Even {
     public static Node convert(int arr[]){
        Node head=new Node(arr[0]);
        Node ma=head;
        for(int i=1;i<arr.length;i++){
            Node temp=new Node(arr[i]);
            ma.next=temp;
            ma=temp;
        }
        return head;

    } 
    public static void print(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }

    }
    public static ArrayList<Integer> fir(Node head){
        if(head==null|| head.next==null){
            return new ArrayList<>();
        }
        Node temp=head;
        ArrayList<Integer> c=new ArrayList<>();
        while(temp!=null && temp.next!=null){
            c.add(temp.data);
            temp=temp.next.next;
        }
        if(temp!=null){
            c.add(temp.data);
        }
        temp=head.next;
        while(temp!=null && temp.next!=null){
            c.add(temp.data);
            temp=temp.next.next;
        }
        if(temp!=null){
            c.add(temp.data);
        }
        return c;
    }
    public static Node sec(Node head){
        if(head==null || head.next==null){
            return head;
        }
        Node odd=head;
        Node evenhead=head.next;
        Node even=evenhead;
        while(even!=null && even.next!=null){
            odd.next=odd.next.next;
            even.next=even.next.next;

            odd=odd.next;
            even=even.next;
        }
        odd.next=evenhead;
        return head;


    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6};  //first the odd indices ele then even connected to each other
         Node head=convert(arr);
        //  1st method
            // ArrayList<Integer> c=fir(head);
            // for(int i=0;i<c.size();i++){
            //     System.out.println(c.get(i));
            // }
        // 2nd method
            head=sec(head);
        print(head);        
    }
}
