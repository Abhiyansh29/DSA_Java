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
public class LengthLL {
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
    public static void main(String[] args) {
        int arr[]={1,5,7,9};
        Node head=convert(arr);
       Node temp=head;
       int cnt=0;
       while(temp!=null){
        cnt++;
        temp=temp.next;
       }
       
       System.out.println(cnt);
    }
}
