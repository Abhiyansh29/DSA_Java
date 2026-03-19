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
public class Questions {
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
    public static boolean Search(Node temp,int ele){
        while(temp!=null){
            if(temp.data==ele){
                return true;
            }
            temp=temp.next;
        }
        return false;
    }
    public static void main(String[] args) {
        int arr[]={1,5,7,9};
        Node head=convert(arr);
        int ele=18;
       Node temp=head;
       System.out.println(Search(temp,ele));
    }
}
