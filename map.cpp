#include<bits/stdc++.h>
using namespace std;
int main(){
    int n;
    cin>>n;
    int arr[n];
    for(int i=0;i<n;i++){
        cin>>arr[i];

    }
    map<int ,int> mpp;
    for(int i=0;i<n;i++){
        mpp[arr[i]]++; //add the number if not there +increment the num
    }
    int q;
    cin>>q;
    for(int i=0;i<q;i++ ){
        int number;
        cin>>number;
        cout<<mpp[number]<<endl;
    }

    for(auto it :mpp){ 
        cout<<it.first<<"->"<<it.second<<endl;   
    }
    return 0;
}