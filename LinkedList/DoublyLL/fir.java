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
public class fir{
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
        System.out.println();
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.back;
        }


    }
    public static void main(String[] args) {
        int arr[]={1,2,5,7,8};
        Node head=convert(arr);
        print(head);
    }
}