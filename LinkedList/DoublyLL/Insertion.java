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
public class Insertion {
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
    public static Node BeHead(Node head, int val){
        Node newHead=new Node(val,head,null);
            head.back=newHead;
        return head;
    }
    public static Node BeTail(Node head,int val){
        if(head.next==null){
            return BeHead(head, val);
        }
        Node temp=head;
        Node prev=null;
        while(temp.next!=null){
            prev=temp;
            temp=temp.next;

        }
        Node newHead=new Node(val,temp,prev);
        prev.next=newHead;
        temp.back=newHead;
        return head;

    }
    public static Node inseKth(Node head,int val,int k){
        if(k==1){
            Node temp=new Node(val,head,null);
            head.back=temp;
            return temp;
        }
        Node temp=head;
        int cnt=1;
        while(temp!=null){
            if(cnt==k){
                break;
            }
            cnt++;
            temp=temp.next;
        }
        Node prev=temp.back;
        Node ne=new Node(val,temp,prev);
       
        prev.next=ne;
         temp.back=ne;
        return head;

    }
    public static void insertBeforeNode(Node node,int val){
        Node prev=node.back;
        Node ne=new Node (val,node,prev);
        prev.next=ne;
        node.back=ne;
    }
     public static void main(String[] args) {
        int arr[]={1,2,5,7,8};
        Node head=convert(arr);

        // add value to head
            // int val=10;
            // head=Behead(head,val)
            // print(newHead);
        // add value before tail
            //  int val=10;
            // head=BeTail(head,val);
            // print(head);
        // Insert before the kth element
            // int val=10;
            // int k=1;
            // head=inseKth(head,val,k);
            // print(head);

        // Insert before the given Node;---never head;
            int val=100;
            insertBeforeNode(head.next.next,val);
            print(head);

        
     }
}
