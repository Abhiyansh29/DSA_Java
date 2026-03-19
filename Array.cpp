#include<bits/stdc++.h>
using namespace std;

// largest element in the array
// int main(){
//     int n;
//     cin>>n;
//     int arr[n];
//     for(int i=0;i<n;i++){
//         cin>>arr[i];
//     }
//     int k=arr[0];
//     for(int i=1;i<n;i++){
//         if(k<arr[i]){
//             k=arr[i];
//         }
//     }
//     cout<<k;
// }

// Second largest element in the array
// int main(){
//     int n;
//     cin>>n;
//     int arr[n];
//     for(int i=0;i<n;i++){
//         cin>>arr[i];
//     }
//     int max=arr[0];
//     int sec_max=0;
//     for(int i=1;i<n;i++){
//         if(max<arr[i]){
//             sec_max=max;
//             max=arr[i];
//         }
//         else if(arr[i]<max && arr[i]>sec_max){
//             sec_max=arr[i];
//         }
//     }
//     cout<<sec_max; 
// }

// second smallest element in the array
// int main(){
//     int n;
//     cin>>n;
//     int arr[n];
//     for(int i=0;i<n;i++){
//         cin>>arr[i];
//     }
//     int min=arr[0];
//     int sec_min=10000;
//     for(int i=1;i<n;i++){
//         if(min>arr[i]){
//             sec_min=min;
//             min=arr[i];
//         }
//         else if(arr[i]>min && arr[i]<sec_min){
//             sec_min=arr[i];
//         }
//     }
   
//     cout<<sec_min; 
// }

// check if array is sorted or not 
// int main(){
//     int n;
//     cin>>n;
//     int arr[n];
//     for(int i=0;i<n;i++){
//         cin>>arr[i];
//     }
//     int c=0;
//     for(int i=0;i<n-1;i++){
//         if(arr[i]>arr[i+1]){
//             cout<<"Not Sorted";
//             c++;
//             break;
//         }
//     }
//     if(c==0){
//         cout<<"Sorted";
//     }
    
    
// }

// remove duplicate elements from array insert unique at starting 
// brute by using hashSet
// int main(){
//     int n;
//     cin>>n;
//     int arr[n];
//     for(int i=0;i<n;i++){
//         cin>>arr[i];
//     }
//     int j=1;
//     int i=0;
//     while(j<n){
//         if(arr[i]==arr[j]){
//             j++;
//         }
//         else{
//             arr[i+1]=arr[j];
//             i++;
//         }
//     }
//     for(int i=0;i<n;i++){
//         cout<<arr[i]<<endl;
//     }

// }


//  left rotate array the array by one


//  left rotate array the array by D

// int main(){
// output=456123
    
//     int arr[]={1,2,3,4,5,6};
//     int n=sizeof(arr)/sizeof(arr[0]);
//     int k=3;
//     int temp[k];  // space comp increase O(k);
//     for(int i=0;i<k;i++){
//         temp[i]=arr[i];

//     }
//     for(int i=k;i<n;i++){
//         arr[i-k]=arr[i];
//     }
//     for(int i=n-k;i<n;i++){
//         arr[i]=temp[i-(n-k)];

//     }
//     for(int i=0;i<n;i++){
//         cout<<arr[i];

//     }

// }

// int main(){
    
    // int arr[]={1,2,3,6,5,6};
    // int n=sizeof(arr)/sizeof(arr[0]);
    // int k=3;
    // reverse(arr,arr+k);
//     reverse(arr+k,arr+n);
//     reverse(arr,arr+n);
    
    // for(int i=0;i<n;i++){
    //     cout<<arr[i];

    // }
//     // extra space comp=O(1)
 
// }

//  move all zeroes to the end 
// int main(){
//     int n;
//     cin>>n;
//     int arr[n];
//     for(int i=0;i<n;i++){
//         cin>>arr[i];
//     }
//     int j=-1;
//     for(int i=0;i<n;i++){
//         if(arr[i]==0){
//             j=i;
//             break;
//         }
//     }
//     if(j!=-1){
//     for(int i=j+1;i<n;i++){
//         if(arr[i]!=0){
//             swap(arr[i],arr[j]);
//             j++;
//         }
//     }
//     }
//      for(int i=0;i<n;i++){
//         cout<<arr[i];
//     }
    // sp comp=O(1)

// }

// linear search
// abhi likha nhi hai dubara krunga
// int main(){
//     int n;
//     cin>>n;
//     int arr[n];
//     for(int i=0;i<n;i++){
//         cin>>arr[i];
//     }
//      int target;
//      cin>>target; 
    
//      for(int i=0;i<n;i++){
//         ;
//     }
// }


// union of two sorted array

// int main(){
//     int n=6;
//     int m=5;
//     int a[]={1,1,2,3,4,5};
//     int b[]={2,3,4,5,6};
//     int i=0;
//     int j=0;
//     vector<int> uni;
//     while(i<n && j<m){
//         if(a[i]<=b[j]){
//             if(uni.size()==0 || uni.back()!=a[i]){
//                 uni.push_back(a[i]);
//             }
//             i++;
//         }
//         else{
//             if(uni.size()==0 || uni.back()!=b[j]){
//                 uni.push_back(b[j]);
//             }
//             j++;
//         }
//     }
//     while(i<n){
        
//             if(uni.size()==0 || uni.back()!=a[i]){
//                 uni.push_back(a[i]);
//             }
//             i++;
        
//     }
//     while(j<m){
       
//             if(uni.size()==0 || uni.back()!=b[j]){
//                 uni.push_back(b[j]);
//             }
//             j++;
        
//     }
//     for(int i=0;i<uni.size();i++){
//         cout<<uni[i];
//     }
// }
// Tc=O(n1+n2);
// sc=O(n1+n2); for returning the ans


//  intersection of two sorted array
// int main(){
//     int n1=8;
//     int n2=7;
//     int a[]={1,2,2,3,3,4,5,6};
//     int b[]={2,3,3,5,6,6,7};
//     int vis[]={0,0,0,0,0,0,0};
//     vector<int> y;
//     for(int i=0;i<n1;i++){
//         for(int j=0;j<n2;j++){
//             if(a[i]==b[j] && vis[j]==0){
//                 y.push_back(a[i]);
//                 vis[j]=1;
//                 break;
//             }
//             if(b[j]>a[i]){
//                 break;
//             }
//         }
//     }
//     for(int i=0;i<y.size();i++){
//         cout<<y[i]<<endl;
//     }
//     // Tc=O(n1*n2);
//     // sc=O(n2);

// }

// int main(){
//     int n1=8;
//     int n2=7;
//     int a[]={1,2,2,3,3,4,5,6};
//     int b[]={2,3,3,5,6,6,7};
//     int i=0;
//     int j=0;
//     vector<int> y;
//     while(i<n1 && j<n2){
//         if(a[i]==b[j]){
//             y.push_back(a[i]);
//             i++;
//             j++;
//         }
//         else if(b[j]<a[i]){
//             j++;
//         }
//         else{
//             i++;
//         }
//     }
//     for(int i=0;i<y.size();i++){
//         cout<<y[i]<<endl;
//     }
// // tc=O(n1+n2);
// // sc=O(1);
// }
