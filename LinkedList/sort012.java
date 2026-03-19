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

public class sort012 {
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
    public static Node sortt(Node head){
        // O(n) tc and O(1) sc bcz we are using one node 
         
        if(head==null || head.next==null){
            return head;
        }
        Node dummyZ=new Node(-1);
        Node dummyO=new Node(-1);
        Node dummyT=new Node(-1);
        Node zero=dummyZ;
        Node one=dummyO;
        Node two=dummyT;
        Node temp=head;
        while(temp!=null){
            if(temp.data==0){
                zero.next=temp;
                zero=zero.next;
            }
            else if(temp.data==1){
                one.next=temp;
                one=one.next;
            }
            else{
                two.next=temp;
                two=two.next;
            }
            temp=temp.next;
        }
        zero.next=(dummyO.next!=null)?dummyO.next:dummyT.next;
        one.next=dummyT.next;
        two.next=null;

        return dummyZ.next;

    }
    public static void main(String[] args) {
        int arr[]={0,0,2,2,1,1};
        Node head=convert(arr);
        //  1ST METHOD
            // Node temp=head;
            // int cn0=0;
            // int cn1=0;
            // int cn2=0;
            // while(temp!=null){
            //     if(temp.data==0){
            //         cn0++;
            //     }
            //     else if(temp.data==1){
            //         cn1++;
            //     }
            //     else{
            //         cn2++;
            //     }
            //     temp=temp.next;
            // }
            // temp=head;
            //  while(temp!=null){
            //     if(cn0>0){
            //         temp.data=0;
            //         cn0--;
            //     }
            //     else if(cn1>0){
            //         temp.data=1;
            //         cn1--;
            //     }
            //     else{
            //         temp.data=2;
            //         cn2--;
            //     }
            //     temp=temp.next;
            // }
            //  Print(head);

        // 2nd method
            // by making dummy ll
            head=sortt(head);
            Print(head);
    }
}
