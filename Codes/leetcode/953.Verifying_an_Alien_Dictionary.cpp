class Solution {
public:
    bool isAlienSorted(vector<string>& words, string order) {
        unordered_map<char,int>mp;
        for(int i=0;i<order.size();i++){
            mp[order[i]]=i;
        }
        for(int i=0;i<words.size()-1;i++){
            string w1=words[i];
            string w2=words[i+1];
            int n=min(w1.length(),w2.length());
            for(int j=0;j<n;j++){
                if(mp[w1[j]]<mp[w2[j]]){
                    break;
                }
                if(mp[w1[j]]>mp[w2[j]]){
                    return false;
                }
                if(j==1 && w1.length()>w2.length()){
                    return false;
                }
            }
        }
        return true;
    }
};