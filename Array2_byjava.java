import java.util.*;

public class Array2_byjava{
    public static void main(String args[]){
         // Longest Consecutive subsequence
    // int n=14;
    // int arr[]={2,3,4,4,100,100,2,3,101,101,102,1,1,1};
    // better O(nlogn)+O(n);
    // int cnt=1;
    // int lastSmall=INT_MIN;
    // int lon=0;
    // for(int i=0;i<n;i++){
    //     if(arr[i]-1==lastSmall){
    //         cnt++;
    //         lastSmall=arr[i];
    //     }
    //     else if(arr[i]!=lastSmall){
    //         cnt=1;
    //         lastSmall=arr[i];
    //     }
    //     lon=max(lon,cnt);

    // }
    // cout<<lon;


    // Optimal  O(2N)
    // int longest=1;
    // HashSet<Integer> y=new HashSet<>();
    // for(int i=0;i<arr.length;i++){
    //     y.add(arr[i]);
    // }
    // for(int it : y){
    //     if(y.contains(it-1)==false){
    //         int cnt=1;
            
    //         int x=it;

    //         while(y.contains(x+1)==true){
    //             x=x+1;
    //             cnt++;
    //         }
    //         longest=    Math.max(longest,cnt);

    //     }
    // }
    // System.out.println(longest);

    // Set matrix zeroes
    // brute
    // make a column and row array then initialize the array 0 then put 1 on the col and row 1
    //  dubara video dekhni hai


    // Rotate image
    Scanner sc=new Scanner(System.in);
    // Brute O(n^2) tc and space com O(n^2)
    //   int arr[][]=new int[4][4];
    //   int ar[][]=new int[4][4];
    //   int k=arr[0].length-1;
    //   for(int i=0;i<arr.length;i++){
    //     for(int j=0;j<arr[i].length;j++){
    //         arr[i][j]=sc.nextInt();
    //         ar[j][k]=arr[i][j];

    //     }
    //     k--;
    //   }
    //   for(int i=0;i<arr.length;i++){
    //     for(int j=0;j<arr[i].length;j++){
    //         System.out.print(ar[i][j]+" ");
            

    //     }
    //     System.out.println();
    //   }

    // without extra space com   better spO(1);
    //    int arr[][]=new int[4][4];
      
    //   for(int i=0;i<arr.length;i++){
    //     for(int j=0;j<arr[i].length;j++){
    //         arr[i][j]=sc.nextInt();
            

    //     }
    // }
    //   for(int i=0;i<arr.length;i++){
    //     for(int j=i+1;j<arr[0].length;j++){
    //         int temp=arr[i][j];
    //         arr[i][j]=arr[j][i];
    //         arr[j][i]=temp;
            

    //     }
    // }
      
    // for(int i=0;i<arr.length;i++){
    //     int k=0;
    //     int y=arr[0].length-1;
    //     while(k<y){
    //         int temp=arr[i][k];
    //         arr[i][k]=arr[i][y];
    //         arr[i][y]=temp;
    //         k++;
    //         y--;
    //     }
    // }
    // for(int i=0;i<arr.length;i++){
    //     for(int j=0;j<arr[0].length;j++){
    //         System.out.print(arr[i][j]+" ");
            

    //     }
    //     System.out.println();
    // }

    // Spiral matrix
     

    
      

    
    
    }
}