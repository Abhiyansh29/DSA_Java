// character hashing

#include <bits/stdc++.h>
using namespace std;
int main(){
    string s;
    cin>>s;

    // int hash[26]={0}; //for small and capital letter size is 26
            // or
    int hash[256]={0}; //for all ascii char no need to minus 'a'
    

    for(int i=0;i<s.size();i++){
        hash[s[i]-'a']++;
    }
    int q;
    cin>>q;
    for(int i=0;i<q;i++){
        char c;
        cin>>c;

        cout<<hash[c-'a']<<endl;


    }
    return 0;

}