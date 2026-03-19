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

public class Insertion {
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
    public static void Print(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
    public static Node insLast(Node head,int ele){
        if(head==null){
            return new Node(ele);
        }

        Node temp=head;

        while(temp.next!=null){
            temp=temp.next;
        }
        Node newNo=new Node(ele);
        temp.next=newNo;
        return head;
    }
    public static Node insAtKth(Node head,int ele,int pos){
        if(head==null){
            if(pos==1){
                return new Node(ele);
            }
        }
        if(pos==1){
            Node temp=new Node(ele,head);
            return temp; 
        }
        int cnt=1;
        Node temp=head;
        while(temp!=null){
            if(cnt==(pos-1)){
                Node el=new Node(ele,temp.next);
                temp.next=el;
                break;
            }
            cnt++;
            temp=temp.next;
        }
        return head;
    }
    public static Node insVal(Node head,int ele,int val){
        if(head==null){
            return null;
        }
        if(head.data==val){
            Node temp=new Node(ele,head);
            return temp;
        }
        
        Node temp=head;
        while(temp!=null){
            if(temp.next.data==val){
                Node el=new Node(ele,temp.next);
                temp.next=el;
                break;
            }
            
            temp=temp.next;
        }
        return head;
    }
    public static void main(String[] args) {
        int arr[]={1,2,5,8};
        Node head=convert(arr);

    // add element at head;

        // Node temp=new Node(5,head);
        // Print(temp);

    // insert element at last

        // head=insLast(head, 7);
        //     Print(head);
    
    // insert at kth position
        // int ele=7;
        // int pos=5;
        // head=insAtKth(head,ele,pos);
        // Print(head);

    // insert el before the value x;
        int ele=7;
        int val=8;
        head=insVal(head, ele,val);
        Print(head);

    }
}
