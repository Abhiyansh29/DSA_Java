#include <bits/stdc++.h>
using namespace std;
int main(){
    // Find misisng number
    // better sol
    // int n;
    // cin>>n;
    // int arr[n];
    // for(int i=0;i<n;i++){
    //     cin>>arr[i];
    // }
    // int ini;
    // cin>>ini;
    // better code sol tc=O(n)....sc=O(n)
    
    // vector<int> y;
    // for(int i=0;i<=ini;i++){
    //     y.push_back(0);
    // }
    // for(int i=0;i<n;i++){
    //     y[arr[i]]=1;
    // }
    // for(int i=1;i<y.size();i++){
    //     if(y[i]==0){
    //         cout<<i;
    //         // break;
    //     }
    // }

    // optimal
    //1 

    // int su=(ini*(ini+1))/2;
    // int su2=0;
    // for(int i=0;i<n;i++){
    //     su2=su2+arr[i];
    // }
    // cout<<su-su2;
// tc=O(n);
// sc=O(1)

// by xor method

// int xo1=0;
// int xo2=0;
// for(int i=0;i<n;i++){
//     xo1=xo1^arr[i];
// }
// for(int i=1;i<=ini;i++){
//     xo2=xo2^i;
// }
// int d=xo2^xo1;
// cout<<d;



//    Max consecutive ones
    // int n;
    // cin>>n;
    // int arr[n];
    // for(int i=0;i<n;i++){
    //     cin>>arr[i];
    // }
    // int cnt=0;
    // int max=0;
    // for(int i=0;i<n;i++){
    //     if(arr[i]==1){
    //         cnt++;
    //         if(cnt>max){
    //             max=cnt;
    //         }
    //     }
    //     else{
    //         cnt=0;
    //     }
    // }
    // cout<<max;


//  find the number that appears once
    // int n;
    // cin>>n;
    // int arr[n];
    // for(int i=0;i<n;i++){
    //     cin>>arr[i];
    // }

    // int xo1=0;
    // for(int i=0;i<n;i++){
    //     xo1=xo1^arr[i];
    // }
    // cout<<xo1;

//    Longest subarray with sum k 
// doubt in this ques
        // OPTIMAL
    //    int arr[]={1,2,3,1,1,1,1,3,3};
    //    int k=6;
    //    int i=0;
    //    int j=0;
    //    int sum=arr[0];
    //    int len=0;
    //    while(i<9 && j<9){
    //     if(sum==k){
    //         len=max(len,j-i+1);
    //         j++;
    //         sum+=arr[j];
    //     }
    //     else if(sum>k){
    //         sum-=arr[i];
    //         i++;
    //     }
    //     else{
    //         j++;
    //         sum+=arr[j];
    //     }
    //    }
    //    cout<<len;

    // count the numbers of subarray with sum=k;
     //    int arr[]={1,2,3,1,1,1,1,3,3};
    //    int k=6;
    //    int i=0;
     //    int j=0;
    //    int sum=arr[0];
    //    int len=0;
    // int cnt=0;
    //    while(i<9 && j<9){
    //     if(sum==k){
    //         cnt++
    //         j++;
    //         sum+=arr[j];
    //     }
    //     else if(sum>k){
    //         sum-=arr[i];
    //         i++;
    //     }
    //     else{
    //         j++;
    //         sum+=arr[j];
    //     }
    //    }
    //    cout<<cnt;

    // Two sum
    // Leetcode solve
    // 

    // Sort an array of 0's and 1's and 2's
    // brute is by sorting
    // better is by counting the o 1 2
    //  
    // Optimal O(n)=tc three pointers
    // int n;
    // cin>>n;
    // int arr[n];
    // for(int i=0;i<n;i++){
    //     cin>>arr[i];
    // }
    // int low=0;
    // int mid=0;
    // int high=n-1;
    // while(mid<=high){
    //     if(arr[mid]==0){
    //         swap(arr[low],arr[mid]);
    //         low++;
    //         mid++;
    //     }
    //     else if(arr[mid]==1){
            
    //         mid++;
    //     }
    //     else{
    //         swap(arr[mid],arr[high]);
    //         high--;
    //     }
        
    // }
    // for(int i=0;i<n;i++){
    //     cout<<arr[i]<<endl;
    // }


    //  Majority elements(N/2)
    // brute =O(n2);
    // better using hashing
    // Optimal by using Moore's voting Algo:-
    // opti

    
    // int n;
    // cin>>n;
    // int arr[n];
    // for(int i=0;i<n;i++){
    //     cin>>arr[i];
    // }
    // int el;
    // int cnt=0;
    // for(int i=0;i<n;i++){
    //     if(cnt==0){
    //         cnt=1;
    //         el=arr[i];
    //     }
    //     else if(arr[i]==el){
    //         cnt++;
    //     }
    //     else{
    //         cnt--;
    //     }
    // }
    // int cnt1=0;
    // for(int i=0;i<n;i++){
    //     if(arr[i]==el){
    //         cnt1++;
    //     }
    // }
    // if(cnt1>n/2){
    //     cout<<el;
    // }
    // else{
    //     cout<<-1;
    // }

    // Maximum subarray Sum 

    // brute O(n^3)
    // better O(n^2)
    // Optimal Kadanes ALgo

    //  int n;
    //  cin>>n;
    //  int arr[n];
    // for(int i=0;i<n;i++){
    //     cin>>arr[i];
    // }
    // int maxx=INT_MIN;
    // int sum=0;
    // int ansStart=-1;
    // // int ansEnd=-1;        //both for to find the length of subarray
    // // int start=-1;
    // for(int i=0;i<n;i++){
    //     if(sum==0){
    //         start=i;   //loop  for to find the length of subarray
    //     }
    //     sum+=arr[i];
    //     if(sum>maxx){
    //         maxx=sum;
    //         ansStart=start;  //both for to find the length of subarray
    //         ansEnd=i;
    //     }
    //     if(sum<0){
    //         sum=0;
    //     }
        
    // }
    // cout<<maxx<<endl;
    // cout<<ansEnd-ansStart+1;


    // Rearrange elements by sign

    // brute O(n) sp=o(n) by making two array ofN/2 size and equal elements of both
    // array is {3,-1,-2,-5,2,-,4};

    // int n=6;
    // int ar[]={3,-1,-2,-5,2,4};
    // int ans[n];
    // int pos=0;
    // int neg=1;
    // for(int i=0;i<n;i++){
    //     if(ar[i]<0){
    //         ans[neg]=ar[i];
    //         neg+=2;
    //     }
    //     else{
    //         ans[pos]=ar[i];
    //         pos+=2;
    //     }
    // }
    // for(int i=0;i<n;i++){
    //     cout<<ans[i]<<endl;
    // }

    // if the number of ele is not equal;
    // int n=6;
    //  int arr[]={3,2,5,-1,-5,6};
    //  vector<int>pos;
    //  vector<int>neg;

    //  for(int i=0;i<n;i++){
    //     if(arr[i]>0){
    //         pos.push_back(arr[i]);
    //     }
    //     else{
    //         neg.push_back(arr[i]);
    //     }
    //  }
    //  if(pos.size()>neg.size()){
    //     for(int i=0;i<neg.size();i++){
    //         arr[2*i]=pos[i];
    //         arr[2*i+1]=neg[i];
    //     }
    //     int ind=neg.size()*2;
    //     for(int i=neg.size();i<pos.size();i++){
    //         arr[ind]=pos[i];
    //         ind++;
    //     }
    //  }
    //  else{
    //     for(int i=0;i<pos.size();i++){
    //         arr[2*i]=pos[i];
    //         arr[2*i+1]=neg[i];
    //     }
    //     int ind=pos.size()*2;
    //     for(int i=pos.size();i<neg.size();i++){
    //         arr[ind]=neg[i];
    //         ind++;
    //     }
    //  }
    //  for(int i=0;i<n;i++){
    //     cout<<arr[i]<<endl;
    //  }


    // Next permutation
    // brute  (generate all permutation then linear search then nextr element  )
    // optimal O(3n)
            // int n=7;
            // int arr[]={2,1,5,4,3,0,0};
            // int ind=-1;
            // for(int i=n-2;i>=0;i--){
            //     if(arr[i]<arr[i+i]){
            //         ind=i;
            //         break;
            //     }
            // }
            // int k=0;
            // if(ind==-1){
            //     // reverse(arr[0],arr[n-1]);
            //     k=1;
            // }
            // if(k==0){
            // for(int i=n-1;i>ind;i--){
            //     if(arr[i]>arr[ind]){
            //           swap(arr[i],arr[ind]);
            //         break;
            //     }
            // }
            // for(int i=0;i<n;i++){
            //     cout<<arr[i]<<endl;
            // }

            // }
            // else{
            //     for(int i=0;i<n;i++){
            //     cout<<arr[i]<<endl;
            // }
            // }
            
    //  element having all the right small
    
    // brute o(N^2)
    // optimal  
    // int n=6; 
    // int arr[]={20,2,12,0,3,6};
    // int minn=INT_MIN;
    // vector<int>c;
    // for(int i=n-1;i>=0;i--){
    //     if(arr[i]>minn){
    //         minn=arr[i];
    //         c.push_back(arr[i]);
    //     }
    // }
    // for(int i=0;i<c.size();i++){
        //     cout<<c[i]<<endl;
    // }
        
        
    // Longest Consecutive subsequence
    int n=14;
    int arr[]={1,1,1,2,2,3,3,4,4,100,100,101,101,102};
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

    // Optimal 
    


   }

