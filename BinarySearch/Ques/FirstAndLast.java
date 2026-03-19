import java.util.Scanner;

public class FirstAndLast {
    public static void main(String[] args) {
        // if(nums.length==0){
        //     return new int[]{-1,-1};
        // }
        // int low=0;
        // int high=nums.length-1;
        // int f=nums.length;
        // while(low<=high){
        //     int mid=low+(high-low)/2;
        //     if(nums[mid]>=target){
        //         f=mid;
        //         high=mid-1;
        //     }
        //     else{
        //         low=mid+1;
        //     }
        // }
        // if(f==nums.length ||nums[f]!=target){
        //     return new int[]{-1,-1};
        // }
        // low=0;
        // high=nums.length-1;
        // int l=nums.length;
        // while(low<=high){
        //     int mid=low+(high-low)/2;
        //     if(nums[mid]>target){
        //         l=mid;
        //         high=mid-1;
        //     }
        //     else{
        //         low=mid+1;
        //     }
        // }
        // if(l==0){
        //     return new int[]{f,l-1};

        // }
        // return new int[]{f,l-1};



        Scanner scn=new Scanner(System.in);
        int n=scn.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=scn.nextInt();
        }
        int tar=scn.nextInt();
        int low=0;
        int high=arr.length-1;
        int first=-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==tar){
                first=mid;
                high=mid-1;
            }
            else if(arr[mid]>tar){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        if(first!=-1){
        low=0;
        high=arr.length-1;
        int last=-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==tar){
                last=mid;
                low=mid+1;
            }
            else if(arr[mid]>tar){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        System.out.println(first);
        System.out.println(last);


        }
        else{
        System.out.println(first);
        System.out.println(-1);
        }

        
    }
}
