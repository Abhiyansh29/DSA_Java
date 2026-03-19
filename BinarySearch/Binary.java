public class Binary {
    public static void main(String[] args) {
        int []a={1,2,3,4,5,6,7};
        int low=0;
        int target=5;
        int high=a.length-1;
        // while(low<=high){
        //     int mid=(low+high)/2;
        //     if(a[mid]==target){
        //         System.out.print(mid);
        //         break;
        //     }
        //     else if(target>a[mid]){
        //         low=mid+1;
        //     }
        //     else{
        //         high=mid-1;
        //     }
        // }

        // By recursion
        System.out.print(func(a,0,high,target));

    }
    public static int func(int a[],int low,int high,int target){
        if(low>high){
            return -1;
        }
        int mid=low+(high-low)/2;
        if(a[mid]==target){
            return mid;
        }
        else if(target>a[mid]){
            return func(a, mid+1, high, target);
        }
        return func(a,low,mid-1,target); 
    }
}
