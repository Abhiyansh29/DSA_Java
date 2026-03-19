public class Bubble{
    public static void main(String[] args) {

        // Bubble Sort
        
        // int arr[]={36,12,8,7,7};
        // int n=arr.length;
        // for(int i=0;i<arr.length-1;i++){
        //     for(int j=0;j<n-1-i;j++){
        //         if(arr[j]>arr[j+1]){
        //             int temp=arr[j];
        //             arr[j]=arr[j+1];
        //             arr[j+1]=temp;
        //         }
        //     }
        // }
        // for(int i=0;i<arr.length;i++){
        //     System.out.print(arr[i]+" ");
        // }


        int arr[]={36,12,8,7,7};
        int n=arr.length;
        for(int i=0;i<arr.length;i++){

            int j=i;
            while(j>0 && arr[j-1]>arr[j]){
                    int temp=arr[j];
                    arr[j]=arr[j-1];
                    arr[j-1]=temp;
                    j--;
            }
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }

    }
}