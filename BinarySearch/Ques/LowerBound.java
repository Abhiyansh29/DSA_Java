
import java.util.*;
public class LowerBound{
public static void main(String[] args) {
    // Lower Bound
            // Scanner scn =new Scanner(System.in);
            // int n=scn.nextInt();
            // int arr[]=new int[n];
            // for(int i=0;i<n;i++){
            //     arr[i]=scn.nextInt();
            // }
            // int tar=scn.nextInt();
            // int ans=n;
            // int l=0;
            // int h=n-1;
            // while(l<=h){
            //     int mid=l+(h-l)/2;
            //     if(arr[mid]>=tar){
            //         ans=mid;
            //         h=mid-1;
            //     }
            
            //     else{
            //         l=mid+1;
            //     }
            // }
            // System.out.println(ans);
            // scn.close();


    // Upper bound

            // Scanner scn =new Scanner(System.in);
            // int n=scn.nextInt();
            // int arr[]=new int[n];
            // for(int i=0;i<n;i++){
            //     arr[i]=scn.nextInt();
            // }
            // int tar=scn.nextInt();
            // int ans=n;
            // int l=0;
            // int h=n-1;
            // while(l<=h){
            //     int mid=l+(h-l)/2;
            //     if(arr[mid]>tar){
            //         ans=mid;
            //         h=mid-1;
            //     }
            
            //     else{
            //         l=mid+1;
            //     }
            // }
            // System.out.println(ans);
            // scn.close();


            // Search insert position\

            // Scanner scn =new Scanner(System.in);
            // int n=scn.nextInt();
            // int arr[]=new int[n];
            // for(int i=0;i<n;i++){
            //     arr[i]=scn.nextInt();
            // }
            // int tar=scn.nextInt();
            // int ans=n;
            // int l=0;
            // int h=n-1;
            // while(l<=h){
            //     int mid=l+(h-l)/2;
            //     if(arr[mid]>=tar){
            //         ans=mid;
            //         h=mid-1;
            //     }
            
            //     else{
            //         l=mid+1;
            //     }
            // }
            // System.out.println(ans);
            // scn.close();


            // Floor and ceil in sorted array

            // Scanner scn =new Scanner(System.in);
            // int n=scn.nextInt();
            // int arr[]=new int[n];
            // for(int i=0;i<n;i++){
            //     arr[i]=scn.nextInt();
            // }
            // int tar=scn.nextInt();
            // int flo=-1;
            // int l=0;
            // int h=n-1;
            // while(l<=h){
            //     int mid=l+(h-l)/2;
            //     if(arr[mid]<=tar){
            //         flo=arr[mid];
            //         l=mid+1;
            //     }
            
            //     else{
            //         h=mid-1;
            //     }
            // }
            // System.out.println(flo);
            // scn.close();



             Scanner scn =new Scanner(System.in);
            int n=scn.nextInt();
            int arr[]=new int[n];
            for(int i=0;i<n;i++){
                arr[i]=scn.nextInt();
            }
            int tar=scn.nextInt();
            int ceil=-1;
            int l=0;
            int h=n-1;
            while(l<=h){
                int mid=l+(h-l)/2;
                if(arr[mid]>=tar){
                    ceil=arr[mid];
                    h=mid-1;
                }
            
                else{
                    l=mid+1;
                }
            }
            System.out.println(ceil);
            scn.close();
             
    }
}