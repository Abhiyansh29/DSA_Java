#include <bits/stdc++.h>
using namespace std;

//Q--Print name n times  

// void print(int i,int n){
//     if(i>n){//base case
//         return;
//     }
//     cout<<"Abhi"<<endl;
//     i++;
//     print(i,n);
    
// }
// int main(){
//     int n;
//     cin>>n;
//      print(1,n);
//      return 0;
// }


// Q--print linearly from 1 to N

// void print(int i,int n){
//     if(i>n){//base case
//         return;
//     }
//     cout<<i<<endl;
//     i++;
//     print(i,n);
    
// }
// int main(){
//     int n;
//     cin>>n;
//      print(1,n);
//      return 0;
// }

// Q--print linearly from N to 1

// void prin(int N){
//   if(N==0){
//     return;
//   }
//   cout<<N<<endl;
//   N--;
//   prin(N);
// }
// int main(){
//   int N;
//   cin>>N;
//   prin(N);
//   return 0;
// }

//  Q--print linearly from 1 to N(backtracking)
// void prin(int n){
//   if(n==0){
//     return;
//   }
//   prin(n-1);
//   cout<<n<<endl;
// }
// int main(){
//   int n;
//   cin>>n;
//   prin(n);
//   return 0;
// }

//  Q--print linearly from N to 1(backtracking)
    // void print(int i,int n){
    //     if(i>n){
    //         return;
    //     }
    //     print(i+1,n);
    //     cout << i <<endl;
    // }
    // int main(){
    //     int n;
    //     cin>>n;
    //     print(1 ,n);
    //     return 0;
    // }

//  Q  --sum of n numbers
// parametrized
// void summ(int n,int sum){
//      if(n==0){
//       cout<<sum;
//       return;
//      }
//      summ(n-1,sum+n);
     
    

// }
// int main(){
//     int n;
//     cin>>n;
//     summ(n,0);
//     return 0;
// }


// functional

//  summ(int n){
//   if(n==0){
//     return 0;
//   }
//   return n+summ(n-1);
//  }
// int main(){
//     int n;
//     cin>>n;
//     int y=summ(n);
//     cout<<y;
//     return 0;
// }


// Q--factorial

// fact(int n){
//   if(n==1){
//     return 1;
//   }
//   return n*fact(n-1);
// }
// int main(){
//     int n;
//     cin>>n;
//     cout<<fact(n);
//     return 0 ;
// }


// Q reverse an array
// void rev(int low,int high,int arr[]){
//   if(low>high){
//     return;
//   }
//   swap(arr[low],arr[high]);
//   rev(low+1,high-1,arr);
//  }
//   int main(){
//     int size;
//     cin>>size;
//     int arr[size];
//     for(int i=0;i<size;i++){
//         cin>>arr[i];
//     }
//     rev(0,size-1,arr);
//     for(int i=0;i<size;i++){
//         cout<<arr[i]<<endl;
//     }
//     return 0;
//   }


// or 

//  void rev(int i,int n,int arr[]){
//         if(i>=n/2){
//             return ;
//         }
//         swap(arr[i],arr[n-i-1]);
//         rev(i+1,n,arr);
//     }
//   int main(){
//     int size;
//     cin>>size;
//     int arr[size];
//     for(int i=0;i<size;i++){
//         cin>>arr[i];
//     }
//     rev(0,size,arr);
//     for(int i=0;i<size;i++){
//         cout<<arr[i]<<endl;
//     }
//     return 0;
//   }


// qString is pallindrome
// bool palin(int i,string &s){
//     if(i>=s.size()/2){
//         return true;
//     }
//     if(s[i]!=s[s.size()-i-1]){
//         return false;
//     }
//     return palin(i+1,s);
// }

// int main(){
//     string s;
//     cin>>s;
//     cout<<palin(0,s);
//     return 0;
// }

// multiple recursion calls
int fibo(int n){
    if(n<=1){
        return n;
    }
    int last=fibo(n-1);
    int  slast=fibo(n-2);
    return last+slast;
}
  int main(){
    int n;
    cin>>n;
    cout<<fibo(n);
    return 0;
  }




