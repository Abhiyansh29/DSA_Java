import java.util.ArrayList;

public class ArrayHard {
    public static void main(String[] args) {
        // Hard
    // Pascal triangle 
        //to find the value at row and col
            //  1st method by r,c..n=r-1;r=c-1;nCr  --brute force finding all fact nCr=n!/r!(n-r)!;
            // 2nd method
                // int row=5;
                // int col=3;
                // int r=row-1;
                // int c=col-1;
                // long res=1;
                // for(int i=0;i<c;i++){
                //     res=res*(r-i);
                //     res=res/(i+1);
                // }
                // System.out.println(res);
        //  print any given row
            // int n=5;
            // for(int c=1;c<=n;c++){
            //     System.out.println(fuNcR(n-1,c-1));
            // }

            // Optimal
                //  int n=6;
                //  int ans=1;
                //  System.out.println(ans);
                //  for(int i=1;i<n;i++){
                //     ans=ans*(n-i);
                //     ans=ans/(i);
                //     System.out.println(ans);
                //  }
        // Pascal triangle full
            // ArrayList<ArrayList<Integer>> c=new ArrayList<ArrayList<Integer>>();
            // int row =6;
            // for(int i=1;i<=row;i++){
            //     ArrayList<Integer> temp=new ArrayList<Integer>();
            //     for(int j=1;j<=i;j++){
            //         temp.add(fuNcR(i-1,j-1));
            //     }
            //     c.add(temp);
            // }
            // for(ArrayList<Integer> y:c){
            //     for(Integer el:y){
            //         System.out.print(el+" ");
            //     }
            //     System.out.println();
            // }

        // optimal
        // int n=6;
        // ArrayList<ArrayList<Long>> c=new ArrayList<ArrayList<Long>>();
        // for(int i=1;i<=n;i++){
        //      ArrayList<Long> temp=new ArrayList<>();
        //      long ans=1;
        //      temp.add(ans);
        //     for(int j=1;j<i;j++){
        //         ans=ans*(i-j);  
        //         ans=ans/(j);
        //         temp.add(ans);
        

        //     }
        //     c.add(temp);
        // }
        // for(ArrayList<Long> y:c){
        //     for(Long d:y ){
        //         System.out.print(d+" ");
        //     }
        //     System.out.println();
        // }


        

             


        
    }
    // pascal row print
    // public static int fuNcR(int row,int col){
    //     int r=row;
    //     int c=col;
    //     int res=1;
    //     for(int i=0;i<c;i++){
    //         res=res*(r-i);
    //         res=res/(i+1);
    //     }
    //     return res;
    // }

   
}
