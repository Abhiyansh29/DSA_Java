import java.util.*;

class Node{
    int data;
    Node next;
    Node back;
    Node(int data1,Node next1,Node back1){
        this.data=data1;
        this.next=next1;
        this.back=back1;
    }
    Node(int data1){
        this.data=data1;
        this.next=null;
        this.back=null;
    }
}
public class Reverse {
    public static Node convert(int arr[]){
        Node head=new Node(arr[0]);
        Node prev=head;
        for(int i=1;i<arr.length;i++){
            Node temp=new Node(arr[i],null,prev);
            prev.next=temp;
            prev=temp;

        }
        return head;
    }
    public static void print(Node head){
        Node temp=head;
        while(temp.next!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;

        }
        System.out.print(temp.data+" ");
       
        }
    public static void main(String[] args) {
        int arr[]={1,2,5,7};
        Node head=convert(arr);
        // by 1st method O(2n) tc only changing data O(n) sc
            // Stack<Integer> st=new Stack<>();
            // Node temp=head;
            // while(temp!=null){
            //     st.push(temp.data);
            // temp=temp.next;
                
            // }
            // temp=head;
            // while(temp!=null){
            //     temp.data=st.pop();
            //     temp=temp.next;
            // }
                // print(head);

        // by 2nd method swapping O(n) 
               // if(head==null || head.next==null){    base case
                //     return null;
                // }
            // Node temp=head;
            // Node last=null;
            // while(temp!=null){
            //     last=temp.back;
            //     temp.back=temp.next;
            //     temp.next=last;
            //     temp=temp.back;
            // }
            // head=last.back;
            // print(head);

    }
}
