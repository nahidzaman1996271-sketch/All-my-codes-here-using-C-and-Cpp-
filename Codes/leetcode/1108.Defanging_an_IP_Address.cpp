class Solution {
public:
    string defangIPaddr(string address) {
    
        string ans = "";

        for(int i=0;i<address.size();i++){
            if(address[i]=='.'0){
                ans+="[.]";
            }
            else{
                ans+=address[i];
            }
        }
        return ans;
    }
};