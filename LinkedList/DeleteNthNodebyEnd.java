public class DeleteNthNodebyEnd {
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
    public static Node del(Node head,int k){
        int cnt=0;
        Node temp=head;
        while(temp!=null){
            cnt++;
            temp=temp.next;
        }
        int r=cnt-k;
        if(r==0){
            head=head.next;
            return head;
        }
        temp=head;
        while(temp!=null){
            
            if(r==1){
                temp.next=temp.next.next;
                break;

            }
            r--;
            temp=temp.next;
        }
        return head;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        Node head=convert(arr);
        // by 1st method

        // int k=5;
        // head=del(head,k);
        // Print(head);

        // 2nd method
        int N=5;
        Node fast=head;
        for(int i=0;i<N;i++){
            fast=fast.next;
        }
        if(fast==null){
            head=head.next;
            Print(head);
        }
        else{
        Node slow=head;
        while (fast.next!=null) {
            fast=fast.next;
            slow=slow.next;
        }
        
    
            slow.next=slow.next.next;
            Print(head);
        }


    }
}
