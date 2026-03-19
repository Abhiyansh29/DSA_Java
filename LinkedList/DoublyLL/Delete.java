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
public class Delete{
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
    public static Node HeaDel(Node head){
        if(head==null||head.next==null){
            return null;
        }
        Node prev=head;
        head=head.next;
        head.back=null;
        prev.next=null;
        return head;
    }
    public static Node TailDel(Node head){
        if(head==null||head.next==null){
            return null;
        }
        Node temp=head;
        while(temp.next.next!=null){
            temp=temp.next;
        }
        temp.next.back=null;
        temp.next=null;
        return head;

    }
    public static Node DelKth(Node head,int k){
        if(head==null||head.next==null){
            return null;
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
        Node front=temp.next;
        if(prev==null && front==null){
            return null;
        }
        else if(prev==null){
            return HeaDel(head);
            
        }
        else if(front==null){
           return  TailDel(head);
            
        }
        else{
            prev.next=front;
            front.back=prev;
            temp.next=null;
            temp.back=null;
        }
        return head;
    }
    public static Node DelbyVal(Node head,int k){
        if(head==null||head.next==null){
            return null;
        }
        Node temp=head;
        
        while(temp!=null){
            if(temp.data==k){
                break;
            }
            
            temp=temp.next;
            
        }
        Node prev=temp.back;
        Node front=temp.next;
        if(prev==null && front==null){
            return null;
        }
        else if(prev==null){
            return HeaDel(head);
            
        }
        else if(front==null){
           return  TailDel(head);
            
        }
        else{
            prev.next=front;
            front.back=prev;
            temp.next=null;
            temp.back=null;
        }
        return head;
    }
    public static void main(String[] args) {
        int arr[]={1,2,5,7,8};
        Node head=convert(arr);
        
        // Delete head

            // head=HeaDel(head);
            // print(head);

        // Delete the tailof dll

            // head=TailDel(head);
            // print(head);

        // Delete kth element
            // int k=1;
            // head=DelKth(head,k);
            
            // print(head);

        // Delete element by value
            // int val=5;
            // head=DelbyVal(head,val);
            // print(head);
         

    }
}