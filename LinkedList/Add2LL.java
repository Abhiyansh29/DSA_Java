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
public class Add2LL {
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
            System.out.print(temp.data);
            temp=temp.next;
        }

    }
    public static Node addLL(Node head,Node head1){
        Node temp=head;
        Node temp1=head1;
        Node dummyNode=new Node(-1);
        Node current=dummyNode;
        int carry=0;
        
        while(temp!=null || temp1!=null){
           int sum=carry;
           if(temp!=null){
                sum+=temp.data;
           }
           if(temp1!=null){
            sum+=temp1.data;
           }
           Node newNode=new Node(sum%10);
           carry=sum/10;
           current.next=newNode;
           current=current.next;
           if(temp!=null){
            temp=temp.next;
           }
           if(temp1!=null){
            temp1=temp1.next;
           }
        }
        if(carry>0){
            Node newNode=new Node(carry);
            current.next=newNode;
        }
        return dummyNode.next;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4};//real number is 4321
        int arr2[]={5,2,4,7};// 7425 
        // answer also in reverse order
         Node head=convert(arr);
        Node head1=convert(arr2);
        Node fin=addLL(head,head1);
        // print(head);   
        // System.out.println();     
        // print(head1);
        print(fin);        
    }
}
