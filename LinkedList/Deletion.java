class Node{
    int data;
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

public class Deletion {
    private static Node convert(int arr[]){
        Node head=new Node(arr[0]);
        Node mover=head;
        for(int i=1 ;i<arr.length;i++){
            Node temp=new Node(arr[i]);
            mover.next=temp;
            mover=temp;
        }
        return head;

    }
    private static Node removeHead(Node head){
        if(head==null){
            return head;
        }
        head=head.next;
        return head;
    }
    public static void Print(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
    public static Node removetail(Node head){
        if(head==null || head.next==null){
            return null;
        }
        Node temp=head;
        while(temp.next.next!=null){
            temp=temp.next;
        }
        temp.next=null;
        return head;
        
    }
    public static Node KthDelete(Node head,int k){
        if(head==null){
            return head;
        }
        if(k==1){
            head=head.next;
            return head;
        }
        int cnt=0;
        Node temp=head;
        Node prev=null;
        while(temp!=null){
            cnt++;
            if(cnt==k){
                prev.next=prev.next.next;
                break;
            }
            
            prev=temp;
            temp=temp.next;
        }
        return head;
    }
    public static Node DeletebyVal(Node head,int k){
        if(head==null){
            return head;
        }
        if(head.data==k){
            head=head.next;
            return head;
        }
        
        Node temp=head;
        Node prev=null;
        while(temp!=null){
         
            if(temp.data==k){
                prev.next=prev.next.next;
                break;
            }
            
            prev=temp;
            temp=temp.next;
        }
        return head;
    }
    public static void main(String[] args) {
        int arr[]={1,2,5,8};
        Node head=convert(arr);

        // remove head 

        // head=removeHead(head);
        // Print(head);

        // remove tail

        // head=removetail(head);
        // Print(head);

        // Delete kth element 

        // int k=3;
        // head=KthDelete(head,k);
        // Print(head);

        // Delete element by value

        int k=1;
        head=DeletebyVal(head,k);
        Print(head);

    }
}
