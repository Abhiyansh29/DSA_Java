import java.util.ArrayList;

public class merge {
    // public static void main(String[] args) {
    //     int arr[]={36,7,8,7};
    //     int n=arr.length-1;
    //     mergedi(arr,0,n);

    //     for(int i=0;i<arr.length;i++){
    //         System.out.println(arr[i]);
    //     }
    // }
    // public static void mergedi(int arr[],int low,int high){
    //     if(low>=high){
    //         return;
    //     }
    //     int mid=(low+high)/2;
    //     mergedi(arr, low, mid);
    //     mergedi(arr ,mid+1, high);
    //     merge(arr ,low,mid, high);
    // }
    // public static void merge(int arr[],int low,int mid,int high){
    //     ArrayList<Integer> c=new ArrayList<>();
    //     int left=low;
    //     int right=mid+1;
    //     while(left<=mid && right<=high){
    //         if(arr[left]<=arr[right]){
    //             c.add(arr[left]);
    //             left++;
    //         }
    //         else{
    //             c.add(arr[right]);
    //             right++;
    //         }
    //     }
    //     while(left<=mid ){
        
    //             c.add(arr[left]);
    //             left++;
            
            
    //     }while(right<=high){
            
    //             c.add(arr[right]);
    //             right++;
            
    //     }
    //     for(int i=low;i<=high;i++){
    //         arr[i]=c.get(i-low);
    //     }
        
    // }
    public static void main(String[] args) {
            int arr[]={-1,-100,3,99};
    int n=4;
    int k=2;
    int temp[]=new int[k];  // space comp increase O(k);
    for(int i=0;i<k;i++){
        temp[i]=arr[i];

    }
    for(int i=k;i<n;i++){
        arr[i-k]=arr[i];
    }
    for(int i=n-k;i<n;i++){
        arr[i]=temp[i-(n-k)];

    }
    for(int i=0;i<n;i++){
        System.out.print(arr[i]+" ");
    //  arr[i];

    }
    }
    
}
