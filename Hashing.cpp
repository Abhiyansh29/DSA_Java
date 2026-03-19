 // number hashing

#include <bits/stdc++.h>
using namespace std;
// int arr[10000000];  //globaly for increase in size or [1e7]
// it will not run in inside main [1e6] will run
int main(){ 
   


    int n;
    cin >> n;
    int arr[n];
    for(int i=0;i<n;i++){
        cin>>arr[i];

    }

    int hash[13]={0};
    for(int i=0;i<n;i++){
        hash[arr[i]]+=1;
    }

    int q;
    cin>>q;
    for(int i=0;i<q;i++){
        int number;
        cin>>number;
        cout<<hash[number]<<endl;
    }
    return 0;

}
