import java.util.Stack;

class Node{
    int data;
    Node next;

    Node(int data1,Node next1){
        this.data =data1;
        this.next=next1;
    }
    Node(int data1){
        this.data =data1;
        this.next=null;
    }
}
public class ReverseLL{
        private static Node convert(int arr[]){
        Node head=new Node(arr[0]);
        Node mover=head; //stores the data address
        for(int i=1;i<arr.length;i++){
            Node temp=new Node(arr[i]);
            mover.next=temp;//next element address store
            mover=temp;
        }
        return head;

    }
     public static void Print(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
    public static Node Reve(Node head){
        Node temp=head;
        Stack<Integer> c=new Stack<>();
        while(temp!=null){
            c.push(temp.data);
            temp=temp.next;
        }
        temp=head;
        while(temp!=null){
           temp.data= c.pop();
            temp=temp.next;
        }
        return head;

    }
    public static Node rev2(Node head){
        Node temp=head;
        Node prev=null;
        
        while(temp!=null){
            Node front=temp.next;
            temp.next=prev;
            prev=temp;
            temp=front;
        }

       
        return prev;

    }
    public static Node reverseR(Node head){
       if(head==null || head.next==null){
        return head;
       }
       Node newH=reverseR(head.next);
       Node front=head.next;
       front.next=head;
       head.next=null;
       return newH;

    }

    public static void main(String[] args) {
         int arr[]={1,2,3,4,7};
        Node head=convert(arr);

        // Method 1
            // head=Reve(head);
            // Print(head);   //spc =O(n)  TC=O(2N)
        // Method 2
        //  head=rev2(head);
        //  Print(head);


        //  Method 3  recursion
        head=reverseR(head);
        Print(head);


    }
}